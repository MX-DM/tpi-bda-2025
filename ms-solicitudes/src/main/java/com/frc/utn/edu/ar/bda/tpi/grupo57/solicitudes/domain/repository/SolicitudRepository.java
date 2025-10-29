package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {
}
