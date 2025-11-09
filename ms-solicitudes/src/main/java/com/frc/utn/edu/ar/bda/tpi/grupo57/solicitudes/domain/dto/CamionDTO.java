package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CamionDTO {
    private String dominio;
    private boolean disponible;
    private Double capacidadPesoKg;
    private Double capacidadVolumenM3;
    private Double costoBaseKm;
    private Double consumoPromedioLxKm;
}
