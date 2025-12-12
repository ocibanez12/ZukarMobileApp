package com.example.tortas_backend.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {

    /**
     * Verifica si el usuario autenticado es administrador
     * @return true si el usuario tiene rol de administrador (rol = 2 o ROLE_ADMIN)
     */
    public static boolean isAdmin() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            System.out.println("SecurityUtil.isAdmin(): No hay autenticación en SecurityContext");
            return false;
        }
        
        String correo = authentication.getName();
        System.out.println("SecurityUtil.isAdmin(): Autenticación encontrada para: " + correo);
        System.out.println("SecurityUtil.isAdmin(): Authorities: " + authentication.getAuthorities());
        
        // Verificar si tiene la authority ROLE_ADMIN
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            System.out.println("SecurityUtil.isAdmin(): Verificando authority: " + authority.getAuthority());
            if ("ROLE_ADMIN".equals(authority.getAuthority())) {
                System.out.println("SecurityUtil.isAdmin(): Usuario es ADMIN (verificado por authority)");
                return true;
            }
        }
        
        System.out.println("SecurityUtil.isAdmin(): Usuario NO es ADMIN (no tiene ROLE_ADMIN en authorities)");
        System.out.println("SecurityUtil.isAdmin(): NOTA: Si el token es antiguo, haz logout y login nuevamente para obtener un token con el rol incluido");
        return false;
    }

    /**
     * Obtiene el correo del usuario autenticado
     * @return el correo del usuario o null si no está autenticado
     */
    public static String getCurrentUserEmail() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return null;
        }
        return authentication.getName();
    }

    /**
     * Verifica si el usuario autenticado es administrador o lanza una excepción
     * @throws org.springframework.security.access.AccessDeniedException si no es admin
     */
    public static void requireAdmin() {
        if (!isAdmin()) {
            throw new org.springframework.security.access.AccessDeniedException("Acceso denegado: se requiere rol de administrador");
        }
    }
}

