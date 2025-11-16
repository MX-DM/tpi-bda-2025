package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.time.Instant;
import java.util.Map;

@Component
public class KeycloakTokenService {

    private final RestClient restClient;
    private final String tokenUrl;
    private final String clientId;
    private final String clientSecret;

    public KeycloakTokenService(
            @Value("${keycloak.token-url}") String tokenUrl,
            @Value("${keycloak.client-id}") String clientId,
            @Value("${keycloak.client-secret}") String clientSecret
    ) {
        this.restClient = RestClient.create();
        this.tokenUrl = tokenUrl;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
    }

    private String cachedToken;
    private Instant tokenExpirationTime;

    public synchronized String getServiceToken() {
        if (cachedToken == null || Instant.now().isAfter(tokenExpirationTime)) {

            MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
            form.add("grant_type", "client_credentials");
            form.add("client_id", clientId);
            form.add("client_secret", clientSecret);

            Map<?,?> response = restClient.post()
                    .uri(tokenUrl)
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .accept(MediaType.APPLICATION_JSON)
                    .body(form)
                    .retrieve()
                    .body(Map.class);

            if (response == null || !response.containsKey("access_token")) {
                throw new IllegalStateException("Token response vacío de Keycloak");
            }

            cachedToken = String.valueOf(response.get("access_token"));

            Object exp = response.get("expires_in"); // puede venir como Number o String
            long seconds = (exp instanceof Number)
                    ? ((Number) exp).longValue()
                    : Long.parseLong(String.valueOf(exp));
            tokenExpirationTime = Instant.now().plusSeconds(seconds - 5); // pequeño margen
        }
        return cachedToken;
    }
}
