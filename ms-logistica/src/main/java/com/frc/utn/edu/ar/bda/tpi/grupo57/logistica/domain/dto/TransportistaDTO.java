package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransportistaDTO {
    private Long transportistaId;
    private String nombre;
    private String apellido;
    private String telefono;
}
