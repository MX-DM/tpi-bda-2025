package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudProgramadaDTO {
    private Long solicitudId;
    private String estado;
    private RutaDTO rutaDTO;
    private UbicacionDTO origenDTO;
    private UbicacionDTO destinoDTO;
    private ContenedorDetalleDTO contenedor;
    private ClienteDTO cliente;
}
