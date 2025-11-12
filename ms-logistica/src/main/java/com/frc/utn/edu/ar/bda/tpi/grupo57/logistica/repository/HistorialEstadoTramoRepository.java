package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.HistorialEstadoTramo;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HistorialEstadoTramoRepository extends JpaRepository<HistorialEstadoTramo, Long> {
    Optional<HistorialEstadoTramo> findTopByTramoOrderByFechaHoraInicioDesc(Tramo tramo);
}

