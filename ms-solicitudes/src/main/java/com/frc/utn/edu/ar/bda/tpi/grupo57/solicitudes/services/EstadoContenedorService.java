package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.EstadoContenedor;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.EstadoSolicitud;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.EstadoContenedorRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EstadoContenedorService {

    private final EstadoContenedorRepository estadoContenedorRepository;

    @Transactional(readOnly = true)
    public EstadoContenedor obtenerPorNombre(String nombre) {
        return estadoContenedorRepository.findByNombre(nombre)
                .orElseThrow(() -> new EntityNotFoundException("EstadoContenedor no encontrado: " + nombre));
    }

    @Transactional
    public EstadoContenedor obtenerOCrear(EstadoContenedor estadoContenedor) {
        if(estadoContenedor.getEstadoContenedorId() != null) {
            return estadoContenedorRepository.findById(estadoContenedor.getEstadoContenedorId())
                    .orElseGet(() -> estadoContenedorRepository.save(estadoContenedor));
        } else {
            return estadoContenedorRepository.save(estadoContenedor);
        }
    }

}