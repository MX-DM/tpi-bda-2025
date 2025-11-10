package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {

    List<Solicitud> findByEstadoSolicitud_Nombre(String s);

    List<Solicitud> findByClienteClienteId(Long clienteId);

    Solicitud findByRutaId(Long rutaId);

    Solicitud findByContenedorContenedorId(Long contenedorId);
}
