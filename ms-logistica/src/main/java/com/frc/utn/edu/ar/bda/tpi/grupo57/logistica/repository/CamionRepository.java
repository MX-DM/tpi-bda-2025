package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Camion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CamionRepository extends JpaRepository<Camion, String> {

    List<Camion> findByCapacidadPesoKgGreaterThanEqualAndCapacidadVolumenM3GreaterThanEqual(Double peso, Double volumen);

    List<Camion> findByDisponibleTrueAndCapacidadPesoKgGreaterThanEqualAndCapacidadVolumenM3GreaterThanEqual(Double peso, Double volumen);

    List<Camion> findByDisponibleTrue();

    List<Camion> findByDisponibleFalse();

}

