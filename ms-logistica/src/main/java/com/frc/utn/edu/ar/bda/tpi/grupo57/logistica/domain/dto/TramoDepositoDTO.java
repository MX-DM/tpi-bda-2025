package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto;

import java.math.BigDecimal;

public record TramoDepositoDTO(
        Long id,
        String destinoNombre,
        Double distanciaKm,
        Integer tiempoEstimadoMinutos,
        BigDecimal costoEstimado,
        Long rutaId
) {}
