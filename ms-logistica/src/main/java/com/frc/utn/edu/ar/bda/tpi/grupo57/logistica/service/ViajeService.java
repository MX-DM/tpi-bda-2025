package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.client.SolicitudesApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ViajeService {

    private final TramoRepository tramoRepository;
    private final CamionRepository camionRepository;
    private final HistorialEstadoTramoRepository historialRepository;
    private final SolicitudesApiClient solicitudesApiClient;

    @Transactional
    public Tramo iniciarViaje(Long tramoId) {
        Tramo tramo = tramoRepository.findById(tramoId)
                .orElseThrow(() -> new NoSuchElementException("Tramo no encontrado"));

        // Determinar si este tramo es el primero en iniciar

        boolean esPrimerTramo = tramo.getRuta().getTramos().stream()
                .allMatch(t -> t.getEstado() == EstadoTramo.SIN_ASIGNAR);

        tramo.setEstado(EstadoTramo.EN_CURSO);
        tramo.setInicioViaje(LocalDateTime.now());
        tramoRepository.save(tramo);
        registrarHistorial(tramo, EstadoTramo.EN_CURSO, "Viaje iniciado por transportista.");

        solicitudesApiClient.notificarContenedorEnTransito(tramo.getRuta().getId());

        if (esPrimerTramo) {
            solicitudesApiClient.notificarSolicitudEnTransito(tramo.getRuta().getId());
        }

        return tramo;
    }

    @Transactional
    public Tramo finalizarViaje(Long tramoId) {
        Tramo tramo = tramoRepository.findById(tramoId)
                .orElseThrow(() -> new NoSuchElementException("Tramo no encontrado"));

        tramo.setEstado(EstadoTramo.FINALIZADO);
        tramo.setFinViaje(LocalDateTime.now());
        tramoRepository.save(tramo);
        registrarHistorial(tramo, EstadoTramo.FINALIZADO, "Viaje finalizado por transportista.");

        if (tramo.getCamion() != null) {
            tramo.getCamion().setDisponible(true);
            camionRepository.save(tramo.getCamion());
        }

        // Determinar si es el último tramo

        boolean esUltimoTramo = tramo.getRuta().getTramos().stream()
                .allMatch(t -> t.getEstado() == EstadoTramo.FINALIZADO);

        if (esUltimoTramo)
            solicitudesApiClient.notificarSolicitudEntregada(tramo.getRuta().getId());
        else
            solicitudesApiClient.notificarContenedorEnDeposito(tramo.getRuta().getId());

        return tramo;
    }

    private void registrarHistorial(Tramo tramo, EstadoTramo estado, String observacion) {
        HistorialEstadoTramo h = new HistorialEstadoTramo();
        h.setTramo(tramo);
        h.setEstado(estado);
        h.setFechaCambio(LocalDateTime.now());
        h.setObservacion(observacion);
        historialRepository.save(h);
    }
}
