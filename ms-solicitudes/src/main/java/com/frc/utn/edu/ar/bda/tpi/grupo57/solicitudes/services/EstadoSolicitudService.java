package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;


import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.EstadoContenedor;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.EstadoSolicitud;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.EstadoSolicitudRepository;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EstadoSolicitudService {

    private final EstadoSolicitudRepository estadoSolicitudRepository;

    @Transactional(readOnly = true)
    public EstadoSolicitud obtenerPorNombre(String nombre) {
        return estadoSolicitudRepository.findByNombre(nombre)
                .orElseThrow(() -> new EntityNotFoundException("EstadoSolicitud no encontrado: " + nombre));
    }

    @Transactional
    public EstadoSolicitud obtenerOCrear(EstadoSolicitud estadoSolicitud) {
        if(estadoSolicitud.getEstadoSolicitudId() != null) {
        return estadoSolicitudRepository.findById(estadoSolicitud.getEstadoSolicitudId())
                .orElseGet(() -> estadoSolicitudRepository.save(estadoSolicitud));
        } else {
            return estadoSolicitudRepository.save(estadoSolicitud);
        }
    }

}
