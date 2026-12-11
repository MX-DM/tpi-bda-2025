package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class AsignacionService {

    private final TramoRepository tramoRepository;
    private final CamionRepository camionRepository;
    private final TransportistaRepository transportistaRepository;
    private final HistorialEstadoTramoRepository historialRepository;

    @Transactional
    public Tramo asignarCamionYTransportista(Long tramoId, String dominioCamion, Long transportistaId) {
        Tramo tramo = tramoRepository.findById(tramoId)
                .orElseThrow(() -> new NoSuchElementException("Tramo no encontrado"));
        Camion camion = camionRepository.findById(dominioCamion)
                .orElseThrow(() -> new NoSuchElementException("Camión no encontrado"));
        Transportista transportista = transportistaRepository.findById(transportistaId)
                .orElseThrow(() -> new NoSuchElementException("Transportista no encontrado"));

        if (!camion.isDisponible())
            throw new IllegalStateException("El camión no está disponible");

        // Asignar
        tramo.setCamion(camion);
        tramo.setTransportista(transportista);
        tramo.setEstado(EstadoTramo.PENDIENTE);

        camion.setDisponible(false);
        camionRepository.save(camion);

        tramoRepository.save(tramo);

        // Historial
        HistorialEstadoTramo h = new HistorialEstadoTramo();
        h.setTramo(tramo);
        h.setEstado(EstadoTramo.PENDIENTE);
        h.setFechaHoraInicio(LocalDateTime.now());
        h.setObservacion("Asignación inicial del tramo.");
        historialRepository.save(h);

        return tramo;
    }

    public List<Tramo> obtenerTramosDeTransportista(Long transportistaId) {
        return tramoRepository.findAllByTransportistaId(transportistaId);
    }
}
