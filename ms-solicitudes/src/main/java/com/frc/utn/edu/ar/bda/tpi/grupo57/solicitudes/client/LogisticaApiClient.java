package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.client;


import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.CreacionRutaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.UbicacionDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LogisticaApiClient {

    private final RestClient logisticaClient;

    /*
    *   UBICACIONES
    */

    public List<UbicacionDTO> getUbicaciones(Long origenId, Long destinoId) {
        return logisticaClient.get()
                .uri("/ubicaciones?origen={origenId}&destino={destinoId}", origenId, destinoId)
                .retrieve()
                .body(new ParameterizedTypeReference<List<UbicacionDTO>>() {});
    }

    public List<UbicacionDTO> crearUbicaciones(List<UbicacionDTO> ubicaciones) {
        return logisticaClient.post()
                .uri("/ubicaciones")
                .body(ubicaciones)
                .retrieve()
                .body(new ParameterizedTypeReference<List<UbicacionDTO>>() {});
    }

    public void modificarUbicacion(Long id, UbicacionDTO ubicacion) {
        logisticaClient.put()
                .uri("/ubicaciones/{id}", id)
                .body(ubicacion)
                .retrieve()
                .body(new ParameterizedTypeReference<UbicacionDTO>() {});
    }

    /*
    *   RUTAS
    */
    public CreacionRutaDTO crearRuta(Long origenId, Long destinoId, Double pesoKgContenedor, Double volumenM3Contenedor) {
        return logisticaClient.post()
                .uri("/rutas?origen={origenId}&destino={destinoId}&peso={pesoKgContenedor}&volumen={volumenM3Contenedor}", origenId, destinoId, pesoKgContenedor, volumenM3Contenedor)
                .retrieve()
                .body(CreacionRutaDTO.class);
    }
}
