package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.Data;
import lombok.Setter;

@Data
@Setter
public class EntregaDTO {
    private Long rutaId;
    private Double costoReal;
    private Integer tiempoReal;
}