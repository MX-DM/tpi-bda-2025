package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HistorialEstadoDTO {
    private String estado;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
}
