package _configs;

import _filters.AdminTokenFilter;
import _filters.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private JwtAuthenticationFilter jwtAuthenticationFilter;
    private AdminTokenFilter adminTokenFilter;

    public SecurityConfig(AdminTokenFilter adminTokenFilter, JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.adminTokenFilter = adminTokenFilter;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    /**
     * Cadena de Seguridad para las rutas de Admin (/priv).
     * Esta cadena tiene mayor prioridad (Order 1).
     */
    @Bean
    @Order(1)
    public SecurityFilterChain adminFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Aplicamos esta configuración SOLO a las rutas que contengan /priv
                .securityMatcher(new AntPathRequestMatcher("/**/priv/**"))

                // 2. Desactivamos CSRF y configuramos sesión stateless
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 3. TODAS las rutas que coincidan (/priv/**) DEBEN estar autenticadas
                .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())

                // 4. Agregamos ÚNICAMENTE el filtro de Admin a esta cadena
                .addFilterBefore(adminTokenFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * Cadena de Seguridad Principal para el resto de la API.
     * Esta cadena tiene menor prioridad (Order 2) y actúa como fallback.
     */
    @Bean
    @Order(2)
    public SecurityFilterChain defaultFilterChain(HttpSecurity http) throws Exception {

        List<String> endpointsPrivados = List.of(
                "/api/auth/user/roles-permisos",
                "/din/hecho/new"
        );

        http
                // Esta cadena se aplica a todas las rutas que NO coincidieron con la anterior
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // Aplicamos las reglas de autorización generales
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(endpointsPrivados.toArray(new String[0])).authenticated()
                        .anyRequest().permitAll() // El resto es público
                )

                // Agregamos ÚNICAMENTE el filtro JWT a esta cadena
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Usamos BCrypt, el codificador fuerte y estándar de la industria.
        return new BCryptPasswordEncoder();
    }
}