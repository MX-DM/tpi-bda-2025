package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto;

import lombok.*;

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
