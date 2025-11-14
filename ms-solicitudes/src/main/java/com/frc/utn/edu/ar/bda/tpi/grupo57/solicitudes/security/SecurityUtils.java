package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;

public final class SecurityUtils {

    public static String extraerKeycloakId(Authentication authentication) {
        return authentication.getName();
    }
}
