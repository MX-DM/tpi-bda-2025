package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreacionRutaDTO {
    private RutaDTO rutaDTO;
    private Integer tiempoEstimado;
    private Double costoEstimado;
}
