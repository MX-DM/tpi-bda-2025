package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service.helper.RouteMetrics;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;


import java.util.List;
import java.util.Map;

@Service
public class GoogleMapsService {

    private final WebClient webClient;

    @Value("${google.maps.api.key}")
    private String apiKey;

    public GoogleMapsService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("https://maps.googleapis.com/maps/api")
                .build();
    }

    /**
     * Llama a la API Distance Matrix de Google para obtener distancia (en km)
     * y duración (en minutos) entre dos coordenadas.
     */
    public RouteMetrics obtenerMetricas(Double latOrigen, Double lngOrigen,
                                        Double latDestino, Double lngDestino) {

        String url = String.format(
                "/distancematrix/json?origins=%f,%f&destinations=%f,%f&key=%s",
                latOrigen, lngOrigen, latDestino, lngDestino, apiKey
        );

        Map<String, Object> response = webClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        if (response == null || !response.containsKey("rows")) {
            return new RouteMetrics(0, 0);
        }

        try {
            List<Map<String, Object>> rows = (List<Map<String, Object>>) response.get("rows");
            Map<String, Object> firstRow = rows.get(0);
            List<Map<String, Object>> elements = (List<Map<String, Object>>) firstRow.get("elements");
            Map<String, Object> firstElement = elements.get(0);

            Map<String, Object> distance = (Map<String, Object>) firstElement.get("distance");
            Map<String, Object> duration = (Map<String, Object>) firstElement.get("duration");

            double distanciaKm = ((Number) distance.get("value")).doubleValue() / 1000.0;
            double duracionMin = ((Number) duration.get("value")).doubleValue() / 60.0;

            return new RouteMetrics(distanciaKm, duracionMin);

        } catch (Exception e) {
            System.err.println("Error parseando respuesta de Google Distance Matrix: " + e.getMessage());
            return new RouteMetrics(0, 0);
        }
    }
}
