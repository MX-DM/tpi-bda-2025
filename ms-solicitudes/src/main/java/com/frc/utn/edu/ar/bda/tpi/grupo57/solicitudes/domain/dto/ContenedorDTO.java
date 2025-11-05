package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContenedorDTO {
    private Long id;
    private Double pesoKg;
    private Double volumenM3;
}
