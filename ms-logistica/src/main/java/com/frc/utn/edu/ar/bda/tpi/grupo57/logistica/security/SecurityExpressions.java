package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security;

public class SecurityExpressions {
    // --- TRANSPORTISTA ---
    public static final String TRANSPORTISTA_ONLY = "hasRole('TRANSPORTISTA')";

    // --- OPERADOR ---
    public static final String OPERADOR_ONLY = "hasRole('OPERADOR')";
    public static final String ADMIN_OR_OPERADOR_OR_CLIENTE = "hasAnyRole('ADMIN','OPERADOR', 'CLIENTE')";

    // --- ADMIN ---
    public static final String ADMIN_OR_OPERADOR = "hasAnyRole('ADMIN','OPERADOR')";

    // --- INTERNAL ---
    public static final String INTERNO_ONLY =  "hasRole('INTERNAL_SERVICE')";
    public static final String INTERNO_OR_ADMIN_OR_OPERADOR = "hasAnyRole('ADMIN','OPERADOR', 'INTERNAL_SERVICE')";
}
