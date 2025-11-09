package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto;

import java.math.BigDecimal;
import java.util.List;

public class GenerateRouteResponse {
    public Long idRuta;
    public Double distanciaTotalKm;
    public Integer tiempoEstimadoTotalMinutos;
    public BigDecimal costoEstimadoTotal;
    public List<TramoResumenDTO> tramos;
}

