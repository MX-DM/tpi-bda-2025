package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class ContenedorPendienteFiltroDTO {
    private Set<String> estados;         // si viene vacío usamos “pendientes por defecto”
    private Long clienteId;
    private Double pesoMin;
    private Double pesoMax;
    private Double volumenMin;
    private Double volumenMax;
}
