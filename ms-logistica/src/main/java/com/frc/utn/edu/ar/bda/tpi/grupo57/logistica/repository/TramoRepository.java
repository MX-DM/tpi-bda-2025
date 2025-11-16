package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.EstadoTramo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TramoRepository extends JpaRepository<Tramo, Long> {

    @Query("""
        SELECT t
        FROM Tramo t
        WHERE t.origen.id = :depositoId
          AND t.estado = com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.EstadoTramo.SIN_ASIGNAR
          AND NOT EXISTS (
              SELECT 1 FROM Tramo tPrev
              WHERE tPrev.ruta = t.ruta
                AND tPrev.destino = t.origen
                AND tPrev.estado <> com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.EstadoTramo.FINALIZADO
          )
    """)
    List<Tramo> findTramosDisponiblesEnDeposito(@Param("depositoId") Long depositoId);

    @Query("""
    SELECT t
    FROM Tramo t
    WHERE t.ruta.id = :rutaId
      AND t.estado <> com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.EstadoTramo.FINALIZADO
    ORDER BY t.id ASC
    """)
    Optional<Tramo> findTramoActualByRutaId(@Param("rutaId") Long rutaId);

    List<Tramo> findAllByTransportistaId(Long transportistaId);
}
