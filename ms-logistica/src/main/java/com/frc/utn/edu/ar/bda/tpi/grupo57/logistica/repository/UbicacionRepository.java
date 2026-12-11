package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.TipoUbicacion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UbicacionRepository extends JpaRepository<Ubicacion, Long> {

    /**
     * Busca depósitos cercanos usando fórmula Haversine (MySQL implementation).
     * Devuelve ubicaciones tipo DEPOSITO dentro de radioKm ordenadas por distancia.
     */
    @Query(value =
            "SELECT u.* FROM ubicacion u " +
                    "WHERE u.tipo_ubicacion = 'DEPOSITO' " +
                    "AND ( 6371 * acos( cos(radians(:lat)) * cos(radians(u.latitud)) * " +
                    "cos(radians(u.longitud) - radians(:lng)) + sin(radians(:lat)) * sin(radians(u.latitud)) ) ) <= :radioKm " +
                    "ORDER BY ( 6371 * acos( cos(radians(:lat)) * cos(radians(u.latitud)) * " +
                    "cos(radians(u.longitud) - radians(:lng)) + sin(radians(:lat)) * sin(radians(u.latitud)) ) ) " +
                    "LIMIT :limit", nativeQuery = true)
    List<Ubicacion> findDepositosCercanos(@Param("lat") double lat,
                                          @Param("lng") double lng,
                                          @Param("radioKm") double radioKm,
                                          @Param("limit") int limit);

    List<Ubicacion> findByTipoUbicacion(TipoUbicacion tipoUbicacion);

}
