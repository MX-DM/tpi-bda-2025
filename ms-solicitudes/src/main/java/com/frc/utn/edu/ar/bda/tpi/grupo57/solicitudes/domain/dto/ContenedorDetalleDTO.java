package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.Data;

import java.util.List;

@Data
public class ContenedorDetalleDTO {
    private Long id;
    private Double pesoKg;
    private Double volumenM3;
    private String estadoActual;

    private List<HistorialEstadoDTO> historial;

    // getters/setters
}