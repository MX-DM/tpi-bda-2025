package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RutaDTO {
    private Long rutaId;
    private Integer cantidadTramos;
    private Integer cantidadDepositos;
    private List<TramoDTO> tramos;
}
