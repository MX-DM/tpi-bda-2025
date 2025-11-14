package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto;

import lombok.Data;
import lombok.Setter;

@Data@Setter
public class EntregaDTO {
    private Long rutaId;
    private double costoReal;
    private Integer tiempoRealSeg;
}
