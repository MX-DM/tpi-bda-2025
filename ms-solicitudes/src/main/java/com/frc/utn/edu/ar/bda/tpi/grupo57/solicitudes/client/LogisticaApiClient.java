package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.client;


import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.CreacionRutaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.RutaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.UbicacionDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.KeycloakTokenService;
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
    private final KeycloakTokenService tokenService;

    /*
    *   UBICACIONES
    */

    public UbicacionDTO getUbicacionActualRuta(Long rutaId) {
        String token = tokenService.getServiceToken();
        return logisticaClient.get()
                .uri("/rutas/{rutaId}/ubicacion", rutaId)
                .header("Authorization", "Bearer " + token)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(UbicacionDTO.class);
    }

    public List<UbicacionDTO> getUbicaciones(Long origenId, Long destinoId) {
        String token = tokenService.getServiceToken();
        return logisticaClient.get()
                .uri("/ubicaciones?origen={origenId}&destino={destinoId}", origenId, destinoId)
                .header("Authorization", "Bearer " + token)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(new ParameterizedTypeReference<List<UbicacionDTO>>() {});
    }

    public UbicacionDTO crearUbicacion(UbicacionDTO ubicacion) {
        String token = tokenService.getServiceToken();
        return logisticaClient.post()
                .uri("/ubicaciones")
                .header("Authorization", "Bearer " + token)
                .accept(MediaType.APPLICATION_JSON)
                .body(ubicacion)
                .retrieve()
                .body(UbicacionDTO.class);
    }

    public void modificarUbicacion(Long id, UbicacionDTO ubicacion) {
        String token = tokenService.getServiceToken();
        logisticaClient.put()
                .uri("/ubicaciones/{id}", id)
                .header("Authorization", "Bearer " + token)
                .accept(MediaType.APPLICATION_JSON)
                .body(ubicacion)
                .retrieve()
                .body(new ParameterizedTypeReference<UbicacionDTO>() {});
    }

    /*
    *   RUTAS
    */
    public CreacionRutaDTO crearRuta(Long origenId, Long destinoId, Double pesoKgContenedor, Double volumenM3Contenedor) {
        String token = tokenService.getServiceToken();
        return logisticaClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/rutas")
                        .queryParam("origen", origenId)
                        .queryParam("destino", destinoId)
                        .queryParam("peso",    pesoKgContenedor)
                        .queryParam("volumen", volumenM3Contenedor)
                        .build())
                .header("Authorization", "Bearer " + token)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(CreacionRutaDTO.class);
    }

    public RutaDTO obtenerRuta(Long id) {
        String token = tokenService.getServiceToken();
        return logisticaClient.get()
                .uri("/rutas/{id}", id)
                .header("Authorization", "Bearer " + token)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(RutaDTO.class);
    }
}
