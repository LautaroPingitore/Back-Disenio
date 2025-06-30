package controllers;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class AdminTokenFilter extends OncePerRequestFilter {

    @Value("${admin.token}")
    private String adminToken;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();

        // Filtramos solo si la ruta empieza con /admin
        if (path.startsWith("/priv")) {
            String token = request.getHeader("X-ADMIN-TOKEN");

            if (token == null || !token.equals(adminToken)) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Token inválido o faltante");
                return;
            }
        }

        filterChain.doFilter(request, response);
    }

}