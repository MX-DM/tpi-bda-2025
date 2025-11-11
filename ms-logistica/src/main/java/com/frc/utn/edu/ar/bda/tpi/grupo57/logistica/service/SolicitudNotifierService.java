package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class SolicitudNotifierService {

    private final WebClient webClient;

    public SolicitudNotifierService(WebClient.Builder builder,
                                    @Value("${solicitudes.base-url}") String baseUrl) {
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    public void notificarContenedorEnTransito(Long rutaId) {
        post("/contenedor-en-transito/" + rutaId);
    }

    public void notificarContenedorEnDeposito(Long rutaId) {
        post("/contenedor-en-deposito/" + rutaId);
    }

    public void notificarSolicitudEntregada(Long rutaId) {
        post("/entregada/" + rutaId);
    }

    public void notificarSolicitudEnTransito(Long rutaId) {
        post("/en-transito/" + rutaId);
    }

    private void post(String endpoint) {
        try {
            webClient.post().uri(endpoint)
                    .retrieve()
                    .toBodilessEntity()
                    .block();
        } catch (Exception e) {
            System.err.println("⚠️ Error notificando a ms-solicitudes: " + e.getMessage());
        }
    }
}
