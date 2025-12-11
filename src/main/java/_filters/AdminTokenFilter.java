package _filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;


@Component
public class AdminTokenFilter extends OncePerRequestFilter {

    @Value("${admin.token}")
    private String adminToken;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String token = request.getHeader("X-ADMIN-TOKEN");

        if (token == null || !token.equals(adminToken)) {
            // Si el token es inválido o no existe, devolvemos 401 Unauthorized
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token invalido o faltante");
            return;
        }

        // --- INICIO DE LA CORRECCIÓN ---
        // 1. Si el token es VÁLIDO, creamos un objeto de autenticación.
        // Usamos "admin" como el principal (el usuario) y null para las credenciales.
        // Le asignamos un rol (autoridad) simple como "ROLE_ADMIN".
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                "admin-user", // Principal (puede ser cualquier objeto o String que identifique al usuario)
                null,         // Credenciales (no son necesarias aquí)
                Collections.singletonList(new SimpleGrantedAuthority("ADMINISTRADOR")) // Lista de roles/permisos
        );

        // 2. Establecemos el objeto de autenticación en el contexto de seguridad.
        // ¡Este es el paso clave! Ahora Spring Security sabe que la petición está autenticada.
        SecurityContextHolder.getContext().setAuthentication(authentication);
        // --- FIN DE LA CORRECCIÓN ---

        // 3. Continuamos con la cadena de filtros.
        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return !path.contains("/priv");
    }
}