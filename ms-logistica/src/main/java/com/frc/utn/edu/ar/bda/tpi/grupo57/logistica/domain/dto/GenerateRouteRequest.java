package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto;

public class GenerateRouteRequest {
    public Long idSolicitud;
    public Long origenId;
    public Long destinoId;
    public Double pesoKg;
    public Double volumenM3;
    // optional params
    public Integer maxEstadiaDias; // optional
}
