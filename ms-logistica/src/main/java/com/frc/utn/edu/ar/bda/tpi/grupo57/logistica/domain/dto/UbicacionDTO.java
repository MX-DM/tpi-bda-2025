package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto;

import lombok.Data;

@Data
public class UbicacionDTO {
    private Long ubicacionId;
    private String direccion;
    private String latitud;
    private String longitud;
    private String tipoUbicacion;
    private Long idCiudad;
}
