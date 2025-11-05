package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudCreadaDTO {
    private Long solicitudId;
    private String estadoSolicitud;
    private ContenedorDetalleDTO contenedor;
    private ClienteDTO cliente;
}