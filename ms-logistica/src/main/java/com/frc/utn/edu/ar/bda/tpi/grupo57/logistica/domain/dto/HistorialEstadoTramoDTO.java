package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistorialEstadoTramoDTO {
    private Long historialEstadoTramoId;
    private String estadoTramo;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
}
