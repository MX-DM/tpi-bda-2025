package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.Data;

@Data
public class ClienteDTO {
    private Long clienteId;
    private String nombre;
    private String apellido;
    private String telefono;
}
