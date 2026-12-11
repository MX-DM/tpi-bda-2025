package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.client;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.EntregaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.KeycloakTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class SolicitudesApiClient {

    private final RestClient solicitudesClient;
    private final KeycloakTokenService tokenService;

    private void post(String path, Object body) {
        try {
            String token = tokenService.getServiceToken();
            solicitudesClient.post()
                    .uri(path)
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .body(body)
                    .header("Authorization", "Bearer " + token)
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception e) {
            System.err.println("⚠️ Error notificando a ms-solicitudes (" + path + "): " + e.getMessage());
        }
    }

    public void notificarContenedorEnTransito(Long rutaId) {
        post("/contenedor-en-transito/" + rutaId, null);
    }

    public void notificarContenedorEnDeposito(Long rutaId) {
        post("/contenedor-en-deposito/" + rutaId, null);
    }

    public void notificarSolicitudEntregada(EntregaDTO entrega) {
        post("/entregada/", entrega);
    }

    public void notificarSolicitudEnTransito(Long rutaId) {
        post("/en-transito/" + rutaId, null);
    }

    public void notificarSolicitudCancelada(Long rutaId) {
        post("/cancelada/" + rutaId, null);
    }
}
