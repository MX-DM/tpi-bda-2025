package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.client;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.EntregaDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class SolicitudesApiClient {

    private final RestClient solicitudesClient;

    @Value("${security.service-token:}")
    private String serviceToken; // opcional, si usás keycloak podés inyectar desde el token service

    private void post(String path) {
        try {
            solicitudesClient.post()
                    .uri(path)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("Authorization", "Bearer " + serviceToken)
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception e) {
            System.err.println("⚠️ Error notificando a ms-solicitudes (" + path + "): " + e.getMessage());
        }
    }

    public void notificarContenedorEnTransito(Long rutaId) {
        post("/contenedor-en-transito/" + rutaId);
    }

    public void notificarContenedorEnDeposito(Long rutaId) {
        post("/contenedor-en-deposito/" + rutaId);
    }

    public void notificarSolicitudEntregada(EntregaDTO entrega) {
        post("/entregada/" + entrega);
    }

    public void notificarSolicitudEnTransito(Long rutaId) {
        post("/en-transito/" + rutaId);
    }

    public void notificarSolicitudCancelada(Long rutaId) {
        post("/cancelada/" + rutaId);
    }
}
