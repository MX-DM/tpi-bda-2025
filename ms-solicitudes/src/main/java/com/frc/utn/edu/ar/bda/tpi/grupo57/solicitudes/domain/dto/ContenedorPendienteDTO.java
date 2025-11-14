package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContenedorPendienteDTO {
    private ContenedorDetalleDTO detalle;
    private UbicacionDTO actual;
    private ClienteDTO cliente;
}