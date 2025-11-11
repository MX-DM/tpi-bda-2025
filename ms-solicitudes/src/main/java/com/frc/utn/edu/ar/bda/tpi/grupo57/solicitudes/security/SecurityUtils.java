package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;

public final class SecurityUtils {

    public static String extraerKeycloakId(Authentication authentication) {
        if (authentication == null || authentication.getPrincipal() == null) {
            return "INVALID";
        }

        // Obtener el identificador del usuario desde el JWT
        String keycloakId;
        Object principal = authentication.getPrincipal();

        if (principal instanceof Jwt jwt) {
            keycloakId = jwt.getClaimAsString("sub"); // o "preferred_username"
        } else {
            keycloakId = authentication.getName();
        }

        return keycloakId;
    }
}
