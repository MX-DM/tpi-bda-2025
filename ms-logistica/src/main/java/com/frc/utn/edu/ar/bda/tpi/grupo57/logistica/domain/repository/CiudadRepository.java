package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CiudadRepository extends JpaRepository<Ciudad, Long> { }
