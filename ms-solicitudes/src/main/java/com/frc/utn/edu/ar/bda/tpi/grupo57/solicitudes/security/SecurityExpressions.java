package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security;

public class SecurityExpressions {

    // --- CLIENTE ---
    public static final String CLIENTE_ONLY = "hasRole('CLIENTE')";

    // --- OPERADOR ---
    public static final String OPERADOR_OR_CLIENTE = "hasAnyRole('OPERADOR','CLIENTE')";

    // --- ADMIN ---
    public static final String ADMIN_OR_OPERADOR = "hasAnyRole('ADMIN','OPERADOR')";

    // --- INTERNAL ---
    public static final String INTERNO_ONLY =  "hasRole('INTERNAL_SERVICE')";
}
