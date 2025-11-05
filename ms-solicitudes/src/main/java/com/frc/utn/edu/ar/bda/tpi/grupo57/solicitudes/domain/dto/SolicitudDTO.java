package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import lombok.Data;

@Data
public class SolicitudDTO {
    private Long solicitudId;
    private String estadoSolicitud;
    private ContenedorDetalleDTO contenedor;
    private ClienteDTO cliente;
}