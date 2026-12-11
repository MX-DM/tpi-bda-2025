package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.EstadoContenedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstadoContenedorRepository extends JpaRepository<EstadoContenedor, Long> {
    public Optional<EstadoContenedor> findByNombre(String nombre);
}
