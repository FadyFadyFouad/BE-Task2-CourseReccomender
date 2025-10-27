package org.example.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ValidationHeader extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();

        // 🔹 Skip Swagger and public endpoints
        if (path.startsWith("/swagger-ui") ||
                path.startsWith("/v3/api-docs") ||
                path.startsWith("/api/courses") && request.getMethod().equalsIgnoreCase("GET") ||
                path.startsWith("/api/authors")) {

            filterChain.doFilter(request, response);
            return;
        }

        String header = request.getHeader("x-validation-report");

        if (!"true".equalsIgnoreCase(header)) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Missing or invalid x-validation-report header");
            return;
        }

        filterChain.doFilter(request, response);
    }
}
