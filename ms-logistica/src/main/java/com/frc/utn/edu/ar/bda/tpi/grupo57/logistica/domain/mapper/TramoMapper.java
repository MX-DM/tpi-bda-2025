package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.mapper;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.TramoDepositoDTO;

public class TramoMapper {

    public static TramoDepositoDTO toDepositoDTO(Tramo t) {
        return new TramoDepositoDTO(
                t.getId(),
                t.getDestino() != null ? t.getDestino().getNombre() : "—",
                t.getDistanciaKm(),
                t.getTiempoEstimadoMinutos(),
                t.getCostoEstimado(),
                t.getRuta() != null ? t.getRuta().getId() : null
        );
    }
}
