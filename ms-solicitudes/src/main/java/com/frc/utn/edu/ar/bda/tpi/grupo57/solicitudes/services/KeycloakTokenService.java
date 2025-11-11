package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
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
            Map response = restClient.post()
                    .uri(tokenUrl)
                    .body(Map.of(
                            "grant_type", "client_credentials",
                            "client_id", clientId,
                            "client_secret", clientSecret
                    ))
                    .retrieve()
                    .body(Map.class);

            assert response != null;
            cachedToken = response.get("access_token").toString();
            tokenExpirationTime = Instant.now()
                    .plusSeconds(Long.parseLong((String) response.get("expires_in")));
        }
        return cachedToken;
    }
}
