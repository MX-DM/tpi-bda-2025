package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudCreacionDTO {
    private ClienteDTO cliente;
    private ContenedorDTO contenedor;
    private UbicacionDTO origen;
    private UbicacionDTO destino;
    private String notas;
}
