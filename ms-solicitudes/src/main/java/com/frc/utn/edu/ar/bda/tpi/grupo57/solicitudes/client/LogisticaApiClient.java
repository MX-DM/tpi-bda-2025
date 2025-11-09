package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.client;


import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.CreacionRutaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.RutaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.UbicacionDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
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
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(new ParameterizedTypeReference<List<UbicacionDTO>>() {});
    }

    public UbicacionDTO crearUbicacion(UbicacionDTO ubicacion) {
        return logisticaClient.post()
                .uri("/ubicaciones")
                .accept(MediaType.APPLICATION_JSON)
                .body(ubicacion)
                .retrieve()
                .body(UbicacionDTO.class);
    }

    public void modificarUbicacion(Long id, UbicacionDTO ubicacion) {
        logisticaClient.put()
                .uri("/ubicaciones/{id}", id)
                .accept(MediaType.APPLICATION_JSON)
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
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(CreacionRutaDTO.class);
    }

    public RutaDTO obtenerRuta(Long id) {
        return logisticaClient.get()
                .uri("/rutas/{id}", id)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(RutaDTO.class);
    }
}
