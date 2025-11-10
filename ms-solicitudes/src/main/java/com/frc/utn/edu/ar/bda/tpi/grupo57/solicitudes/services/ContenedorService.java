package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;


import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.ContenedorDetalleDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.HistorialEstadoDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.exception.CambioDeEstadoInvalidoException;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.exception.NoAplicaException;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.ContenedorRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.HistorialEstadoContenedorRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.SolicitudRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@Transactional
@AllArgsConstructor
public class ContenedorService {

    private final ContenedorRepository contenedorRepository;
    private final HistorialEstadoContenedorRepository historialRepository;
    private final EstadoContenedorService estadoContenedorService;
    private final SolicitudRepository  solicitudRepository;
    public Contenedor obtenerOCrear(Contenedor contenedor) {
        if (contenedor.getContenedorId() == null) {
            return crearContenedor(contenedor);
        } else {
            return contenedorRepository.findById(contenedor.getContenedorId()).orElseGet(()->
                crearContenedor(contenedor));
        }
    }

    public Contenedor crearContenedor(Contenedor contenedor) {
        contenedor.setEstadoContenedor(estadoContenedorService.obtenerPorNombre(EstadoContenedor.EnEspera));
        Contenedor contenedorPeristido = contenedorRepository.save(contenedor);

        HistorialEstadoContenedor historial = new HistorialEstadoContenedor();
        historial.setContenedor(contenedorPeristido);
        historial.setEstadoContenedor(contenedorPeristido.getEstadoContenedor());
        historial.setFechaInicio(LocalDateTime.now());
        historialRepository.save(historial);

        return contenedorPeristido;
    }

    @Transactional(readOnly = true)
    public Contenedor obtenerPorId(Long id) {
        return contenedorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contenedor no encontrado"));
    }

    public void eliminar(Long id) {
        contenedorRepository.deleteById(id);
    }

    public List<Contenedor> obtenerTodos() {
        return contenedorRepository.findAll();
    }

    public boolean estaEnBorradorLaSolicitudDelContenedor(Long contenedorId){
        Solicitud solicitud = solicitudRepository.findByContenedorContenedorId(contenedorId);
        if (solicitud == null) {
            return false;
        }
        return solicitud.getEstadoSolicitud().getNombre().equals(EstadoSolicitud.EnBorrador);
    }

    public Contenedor modificarContenedor(Long id, Contenedor contenedor) {
        if(!Objects.equals(contenedor.getContenedorId(), id)) {
            throw new NoAplicaException("Solicitud inválida. Los IDs no coinciden.");
        }
        contenedorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contenedor no encontrado"));

        if(!estaEnBorradorLaSolicitudDelContenedor(id)) {
            throw new NoAplicaException("No se puede modificar un contenedor que ya está en camino.");
        }

        return contenedorRepository.save(contenedor);
    }

    public ContenedorDetalleDTO obtenerContenedorConHistorial(Long id) {
        Contenedor contenedor = contenedorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contenedor no encontrado"));

        List<HistorialEstadoContenedor> historiales = historialRepository
                .findByContenedorContenedorIdOrderByFechaInicioAsc(id);

        ContenedorDetalleDTO dto = new ContenedorDetalleDTO();
        dto.setId(contenedor.getContenedorId());
        dto.setPesoKg(contenedor.getPesoKg());
        dto.setVolumenM3(contenedor.getVolumenM3());
        dto.setEstadoActual(contenedor.getEstadoContenedor().getNombre());

        dto.setHistorial(
                historiales.stream()
                        .map(h -> {
                            HistorialEstadoDTO hd = new HistorialEstadoDTO();
                            hd.setEstado(h.getEstadoContenedor().getNombre());
                            hd.setFechaInicio(h.getFechaInicio());
                            hd.setFechaFin(h.getFechaFin());
                            return hd;
                        })
                        .toList()
        );

        return dto;
    }

    public boolean existsById(Long id) {
        return contenedorRepository.existsById(id);
    }

    public void agregarHistorialAContenedor(Contenedor contenedor, EstadoContenedor estadoContenedor) {
        if(!contenedor.getEstadoContenedor().puedeAvanzarA(estadoContenedor)) {
            throw new CambioDeEstadoInvalidoException("El cambio de estado del contenedor de '"+ contenedor.getEstadoContenedor().getNombre() + "' a '" + estadoContenedor.getNombre() + "' es inválido.");
        }
        HistorialEstadoContenedor ultimo = obtenerUltimoHistorial(contenedor);

        ultimo.setFechaFin(LocalDateTime.now());

        historialRepository.save(ultimo);

        HistorialEstadoContenedor historial = new HistorialEstadoContenedor();
        historial.setFechaInicio(LocalDateTime.now());
        historial.setContenedor(contenedor);
        historial.setEstadoContenedor(estadoContenedor);

        historialRepository.save(historial);
    }

    private HistorialEstadoContenedor obtenerUltimoHistorial(Contenedor contenedor) {
        List<HistorialEstadoContenedor> listaHistorial = historialRepository.findByContenedorContenedorIdOrderByFechaInicioAsc(contenedor.getContenedorId());
        HistorialEstadoContenedor ultimo =  new HistorialEstadoContenedor();
        for (HistorialEstadoContenedor historial : listaHistorial) {
            if (historial.getFechaFin() == null){
                ultimo = historial;
                break;
            }
        }

        return ultimo;
    }
}

