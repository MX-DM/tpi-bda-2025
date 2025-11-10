package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security;

public class SecurityExpressions {

    // --- CLIENTE ---
    public static final String CLIENTE_ONLY = "hasRole('CLIENTE')";

    // --- OPERADOR ---
    public static final String OPERADOR_ONLY = "hasRole('OPERADOR')";
    public static final String OPERADOR_OR_OWNER = "hasRole('OPERADOR') or @clienteSecurity.isOwner(#id, authentication)";
    public static final String OPERADOR_OR_OWNER_CONTENEDOR = "hasRole('OPERADOR') or @contenedorSecurity.isOwner(#id, authentication)";
    public static final String OPERADOR_OR_OWNER_SOLICITUD = "hasRole('OPERADOR') or @solicitudSecurity.isOwner(#id, authentication)";
    public static final String CLIENTE_ONLY_NUEVA_SOLICITUD =
            "hasRole('CLIENTE') and @solicitudSecurity.puedeCrearSolicitud(#solicitud, authentication)";

    // --- ADMIN ---
    public static final String ADMIN_ONLY = "hasRole('ADMIN')";
    public static final String ADMIN_OR_OPERADOR = "hasAnyRole('ADMIN','OPERADOR')";

    // --- INTERNAL ---
    public static final String INTERNO_ONLY =  "hasRole('INTERNO')";
}
