package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.exception.AccesoNoAutorizado;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.EntregaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.client.SolicitudesApiClient;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security.TransportistaSecurity;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ViajeService {

    private final TramoRepository tramoRepository;
    private final CamionRepository camionRepository;
    private final HistorialEstadoTramoRepository historialRepository;
    private final SolicitudesApiClient solicitudesApiClient;
    private final EntregaService entregaService;
    private final TransportistaRepository transportistaRepository;

    @Transactional
    public Tramo iniciarViaje(Long tramoId) {
        Tramo tramo = tramoRepository.findById(tramoId)
                .orElseThrow(() -> new NoSuchElementException("Tramo no encontrado"));

        boolean esPrimerTramo = tramo.getRuta().getTramos().stream()
                .filter(t -> !t.getId().equals(tramoId))
                .allMatch(t -> t.getEstado() != EstadoTramo.EN_CURSO && t.getEstado() != EstadoTramo.FINALIZADO);

        // Cerrar historial anterior (por ejemplo, PENDIENTE)
        cerrarHistorialActual(tramo);

        tramo.setEstado(EstadoTramo.EN_CURSO);
        tramo.setInicioViaje(LocalDateTime.now());
        tramoRepository.save(tramo);

        registrarNuevoHistorial(tramo, EstadoTramo.EN_CURSO, "Viaje iniciado por transportista.");

        // marcar camión ocupado
        if (tramo.getCamion() != null) {
            tramo.getCamion().setDisponible(false);
            camionRepository.save(tramo.getCamion());
        }

        if (esPrimerTramo) {
            solicitudesApiClient.notificarSolicitudEnTransito(tramo.getRuta().getId());
        } else {
            solicitudesApiClient.notificarContenedorEnTransito(tramo.getRuta().getId());
        }

        return tramo;
    }

    @Transactional
    public Tramo finalizarViaje(Long tramoId) {
        Tramo tramo = tramoRepository.findById(tramoId)
                .orElseThrow(() -> new NoSuchElementException("Tramo no encontrado"));

        cerrarHistorialActual(tramo);

        tramo.setEstado(EstadoTramo.FINALIZADO);
        tramo.setFinViaje(LocalDateTime.now());
        tramoRepository.save(tramo);

        registrarNuevoHistorial(tramo, EstadoTramo.FINALIZADO, "Viaje finalizado por transportista.");

        if (tramo.getCamion() != null) {
            tramo.getCamion().setDisponible(true);
            camionRepository.save(tramo.getCamion());
        }

        Ruta ruta = tramo.getRuta();
        boolean esUltimoTramo = ruta.getTramos().stream()
                .allMatch(t -> t.getEstado() == EstadoTramo.FINALIZADO);

        // Proceso de notificacion final de la ruta. Importante!!
        if (esUltimoTramo) {
            EntregaDTO entrega = entregaService.generarEntregaDTO(ruta);
            solicitudesApiClient.notificarSolicitudEntregada(entrega);
        } else {
        // Notificacion de fin de tramo
            solicitudesApiClient.notificarContenedorEnDeposito(ruta.getId());
        }

        return tramo;
    }


    // ----------------------------------------------------------------------

    private void registrarNuevoHistorial(Tramo tramo, EstadoTramo estado, String observacion) {
        HistorialEstadoTramo nuevo = new HistorialEstadoTramo();
        nuevo.setTramo(tramo);
        nuevo.setEstado(estado);
        nuevo.setFechaHoraInicio(LocalDateTime.now());
        nuevo.setObservacion(observacion);
        historialRepository.save(nuevo);
    }

    private void cerrarHistorialActual(Tramo tramo) {
        historialRepository.findTopByTramoOrderByFechaHoraInicioDesc(tramo)
                .ifPresent(historial -> {
                    if (historial.getFechaHoraFin() == null) {
                        historial.setFechaHoraFin(LocalDateTime.now());
                        historialRepository.save(historial);
                    }
                });
    }

    public void puedeActualizarTramo(Long tramoId, Authentication authentication) {
        TransportistaSecurity transportistaSecurity = new TransportistaSecurity(tramoRepository);

        if(!transportistaSecurity.puedeActualizarTramo(tramoId, authentication)){
            throw new AccesoNoAutorizado("Acceso no Autorizado del TRANSPORTISTA al TRAMO");
        }
    }
}

