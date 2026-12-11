package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TramoDTO {
    private Long tramoId;
    private TipoTramoDTO tipoTramo;
    private TransportistaDTO transportista;
    private CamionDTO camion;
    private Double costoAproximado;
    private LocalDateTime fechaHoraInicioEstimada;
    private LocalDateTime fechaHoraFinEstimada;
    private List<HistorialEstadoTramoDTO> historialEstados;
}
