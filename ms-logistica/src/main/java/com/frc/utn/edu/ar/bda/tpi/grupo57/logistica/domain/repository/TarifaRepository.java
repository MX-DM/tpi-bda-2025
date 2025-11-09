package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tarifa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface TarifaRepository extends JpaRepository<Tarifa, Long> {

    @Query("SELECT t FROM Tarifa t WHERE :fecha BETWEEN t.fechaVigenciaInicio AND t.fechaVigenciaFin ORDER BY t.fechaVigenciaInicio DESC")
    List<Tarifa> findVigentes(@Param("fecha") LocalDate fecha);
}

