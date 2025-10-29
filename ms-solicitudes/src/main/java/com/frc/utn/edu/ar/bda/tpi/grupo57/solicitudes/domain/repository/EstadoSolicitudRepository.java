package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.EstadoSolicitud;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstadoSolicitudRepository extends JpaRepository<EstadoSolicitud, Long> {
}
