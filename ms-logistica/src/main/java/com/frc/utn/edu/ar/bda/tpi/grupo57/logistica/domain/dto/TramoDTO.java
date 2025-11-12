package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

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
