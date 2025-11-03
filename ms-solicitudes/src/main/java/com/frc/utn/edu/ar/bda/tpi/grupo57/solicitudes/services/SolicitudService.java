package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.*;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final ClienteService clienteService;
    private final ContenedorService contenedorService;
    private final EstadoSolicitudService estadoSolicitudService;

    /**
     * Crea una nueva solicitud con estado inicial "Pendiente".
     */
    public Solicitud crearSolicitud(Solicitud solicitud) {
        Cliente cliente = clienteService.obtenerOCrear(solicitud.getCliente());
        Contenedor contenedor = contenedorService.obtenerOCrear(solicitud.getContenedor());
        EstadoSolicitud estadoInicial = estadoSolicitudService.obtenerPorNombre("Pendiente");

        solicitud.setCliente(cliente);
        solicitud.setContenedor(contenedor);
        solicitud.setEstadoSolicitud(estadoInicial);
        solicitud.setFechaCreacion(LocalDateTime.now());

        return solicitudRepository.save(solicitud);
    }

    /**
     * Cambia el estado de una solicitud existente.
     */
    public Solicitud cambiarEstado(Integer solicitudId, String nuevoEstadoNombre) {
        Solicitud solicitud = solicitudRepository.findById(solicitudId)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada"));

        EstadoSolicitud nuevoEstado = estadoSolicitudService.obtenerPorNombre(nuevoEstadoNombre);

        solicitud.setEstadoSolicitud(nuevoEstado);
        solicitud.setFechaActualizacion(LocalDateTime.now());

        return solicitudRepository.save(solicitud);
    }

    /**
     * Listar solicitudes, con filtros opcionales por cliente o estado.
     */
    @Transactional(readOnly = true)
    public List<Solicitud> listarSolicitudes(Optional<Integer> clienteId, Optional<String> estadoNombre) {
        if (clienteId.isPresent()) {
            return solicitudRepository.findByCliente_Id(clienteId.get());
        }
        if (estadoNombre.isPresent()) {
            return solicitudRepository.findByEstadoSolicitud_Nombre(estadoNombre.get());
        }
        return solicitudRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Solicitud obtenerPorId(Integer id) {
        return solicitudRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada"));
    }

    public void eliminar(Integer id) {
        if (!solicitudRepository.existsById(id)) {
            throw new EntityNotFoundException("Solicitud no encontrada");
        }
        solicitudRepository.deleteById(id);
    }
}
