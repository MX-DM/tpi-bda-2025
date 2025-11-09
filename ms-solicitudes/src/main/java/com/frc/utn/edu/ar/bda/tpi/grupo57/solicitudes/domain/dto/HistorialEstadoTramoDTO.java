package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistorialEstadoTramoDTO {
    private Long historialEstadoTramoId;
    private String estadoTramo;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
}
