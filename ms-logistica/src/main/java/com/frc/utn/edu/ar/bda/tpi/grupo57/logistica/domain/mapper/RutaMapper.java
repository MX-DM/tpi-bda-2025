package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.mapper;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;

import java.util.List;
import java.util.stream.Collectors;

public class RutaMapper {

    public static RutaDTO toDto(Ruta ruta) {
        if (ruta == null) return null;

        RutaDTO dto = new RutaDTO();
        dto.setRutaId(ruta.getId());
        dto.setCantidadTramos(ruta.getCantidadTramos());
        dto.setCantidadDepositos(
                (int) ruta.getTramos().stream()
                        .filter(t -> t.getDestino().getTipoUbicacion() == TipoUbicacion.DEPOSITO)
                        .count()
        );
        dto.setTramos(toTramoDtoList(ruta.getTramos()));
        return dto;
    }

    private static List<TramoDTO> toTramoDtoList(List<Tramo> tramos) {
        return tramos.stream().map(RutaMapper::toTramoDto).collect(Collectors.toList());
    }

    private static TramoDTO toTramoDto(Tramo tramo) {
        TramoDTO dto = new TramoDTO();
        dto.setTramoId(tramo.getId());
        dto.setTipoTramo(toTipoTramoDto(tramo.getTipoTramo()));
        dto.setCamion(toCamionDto(tramo.getCamion()));
        dto.setTransportista(toTransportistaDto(tramo.getTransportista()));
        dto.setCostoAproximado(tramo.getCostoEstimado() != null ? tramo.getCostoEstimado().doubleValue() : 0.0);
        dto.setFechaHoraInicioEstimada(tramo.getInicioViaje());
        dto.setFechaHoraFinEstimada(tramo.getFinViaje());
        dto.setHistorialEstados(toHistorialDtoList(tramo.getHistorialEstados()));
        return dto;
    }

    private static List<HistorialEstadoTramoDTO> toHistorialDtoList(List<HistorialEstadoTramo> historial) {
        if (historial == null) return List.of();
        return historial.stream()
                .map(h -> new HistorialEstadoTramoDTO(
                        h.getId(),
                        h.getEstado().name(),
                        h.getFechaHoraInicio(),
                        h.getFechaHoraFin()
                ))
                .collect(Collectors.toList());
    }

    private static CamionDTO toCamionDto(Camion camion) {
        if (camion == null) return null;
        return new CamionDTO(
                camion.getDominio(),
                camion.isDisponible(),
                camion.getCapacidadPesoKg(),
                camion.getCapacidadVolumenM3(),
                camion.getCostoBaseKm(),
                camion.getConsumoPromedioLxKm()
        );
    }

    private static TransportistaDTO toTransportistaDto(Transportista transportista) {
        if (transportista == null) return null;
        return new TransportistaDTO(
                transportista.getId(),
                transportista.getNombre(),
                transportista.getApellido(),
                transportista.getTelefono()
        );
    }

    private static TipoTramoDTO toTipoTramoDto(TipoTramo tipoTramo) {
        if (tipoTramo == null) return null;
        return new TipoTramoDTO(
                tipoTramo.name()
        );
    }
}
