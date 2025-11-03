package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;


import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Contenedor;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.ContenedorRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ContenedorService {

    private final ContenedorRepository contenedorRepository;

    public Contenedor obtenerOCrear(Contenedor contenedor) {
        return contenedorRepository.findById(contenedor.getContenedorId())
                .orElseGet(() -> contenedorRepository.save(contenedor));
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

    public Contenedor modificarContenedor(Contenedor contenedor) {
        contenedorRepository.findById(contenedor.getContenedorId())
                .orElseThrow(() -> new EntityNotFoundException("Contenedor no encontrado"));
        return contenedorRepository.save(contenedor);
    }
}

