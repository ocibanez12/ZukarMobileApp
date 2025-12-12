package com.example.tortas_backend.config;

import com.example.tortas_backend.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger logger = Logger.getLogger(JwtAuthenticationFilter.class.getName());

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        // Permitir peticiones OPTIONS (preflight de CORS) sin autenticación
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            chain.doFilter(request, response);
            return;
        }

        final String authorizationHeader = request.getHeader("Authorization");
        final String requestPath = request.getRequestURI();

        logger.info("Procesando petición: " + request.getMethod() + " " + requestPath);
        logger.info("Header Authorization presente: " + (authorizationHeader != null));
        if (authorizationHeader != null) {
            logger.info("Header Authorization comienza con 'Bearer ': " + authorizationHeader.startsWith("Bearer "));
        }

        // Si hay un header de autorización, intentar validar el token
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            String jwt = authorizationHeader.substring(7);
            logger.info("Token encontrado en header para: " + requestPath);
            try {
                String correo = jwtUtil.extractCorreo(jwt);
                logger.info("Correo extraído del token: " + correo);
                
                if (correo == null) {
                    logger.warning("No se pudo extraer correo del token");
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\":\"No se pudo extraer correo del token\"}");
                    return;
                }
                
                boolean isValid = jwtUtil.validateToken(jwt, correo);
                logger.info("Validación del token: " + isValid);
                
                if (isValid) {
                    // Token válido, extraer rol y establecer autenticación
                    Integer rol = null;
                    try {
                        rol = jwtUtil.extractRol(jwt);
                    } catch (Exception e) {
                        logger.warning("No se pudo extraer rol del token (token antiguo?), usando rol por defecto: " + e.getMessage());
                        rol = 1; // Rol por defecto para tokens antiguos
                    }
                    
                    logger.info("Token válido para correo: " + correo + " con rol: " + rol);
                    
                    // Crear authorities basadas en el rol
                    List<SimpleGrantedAuthority> authorities = new ArrayList<>();
                    if (rol != null && rol == 2) {
                        // Rol 2 = Administrador
                        authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
                    } else {
                        // Rol 1 = Usuario común (o por defecto si no se encuentra)
                        authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
                    }
                    
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            correo, null, authorities);
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                    logger.info("Autenticación establecida para: " + correo + " con authorities: " + authorities);
                } else {
                    // Token inválido o expirado
                    logger.warning("Token inválido o expirado para correo: " + correo);
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\":\"Token inválido o expirado\"}");
                    return;
                }
            } catch (Exception e) {
                // Token inválido o malformado
                logger.severe("Error al procesar token: " + e.getMessage());
                e.printStackTrace();
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                String errorMessage = e.getMessage() != null ? e.getMessage() : "Error desconocido";
                response.getWriter().write("{\"error\":\"Token inválido: " + errorMessage + "\"}");
                return;
            }
        } else {
            // No hay token en el header
            // Si el endpoint requiere autenticación, Spring Security rechazará con 403
            // Si el endpoint es público, Spring Security permitirá el acceso
            // No hacer nada aquí, dejar que Spring Security maneje la autorización
            logger.info("No se encontró header de autorización para: " + requestPath + " - Spring Security manejará la autorización");
        }

        // Verificar si la autenticación se estableció correctamente ANTES de continuar
        if (SecurityContextHolder.getContext().getAuthentication() != null) {
            logger.info("Autenticación presente en SecurityContext: " + SecurityContextHolder.getContext().getAuthentication().getName());
            logger.info("Autenticación es autenticada: " + SecurityContextHolder.getContext().getAuthentication().isAuthenticated());
        } else {
            logger.warning("NO hay autenticación en SecurityContext para: " + requestPath);
        }

        chain.doFilter(request, response);
    }
}

