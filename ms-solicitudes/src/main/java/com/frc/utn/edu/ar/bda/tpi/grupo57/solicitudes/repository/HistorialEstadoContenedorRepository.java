package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.HistorialEstadoContenedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistorialEstadoContenedorRepository extends JpaRepository<HistorialEstadoContenedor, Long> {
    List<HistorialEstadoContenedor> findByContenedorContenedorIdOrderByFechaInicioAsc(Long contenedorId);
}
