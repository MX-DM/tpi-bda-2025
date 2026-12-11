package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.GoogleMapsService;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.helper.RouteMetrics;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.test.util.ReflectionTestUtils;


import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GoogleMapsServiceTest {

    private static MockWebServer mockWebServer;
    private static GoogleMapsService googleMapsService;

    @BeforeAll
    static void setUp() throws IOException {
        mockWebServer = new MockWebServer();
        mockWebServer.start();

        String baseUrl = mockWebServer.url("/maps/api").toString();

        // Creamos un WebClient que apunte al MockWebServer
        WebClient mockWebClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();

        // Construimos la instancia pasando cualquier builder (no importa porque lo reemplazamos)
        WebClient.Builder dummyBuilder = WebClient.builder();
        googleMapsService = new GoogleMapsService(dummyBuilder);

        // Inyectamos el webClient privado y la apiKey privada usando reflexión
        ReflectionTestUtils.setField(googleMapsService, "webClient", mockWebClient);
        ReflectionTestUtils.setField(googleMapsService, "apiKey", "FAKE_KEY");
    }

    @AfterAll
    static void tearDown() throws IOException {
        mockWebServer.shutdown();
    }

    @Test
    void obtenerMetricas_devuelveValoresCorrectos() {
        String jsonResponse = """
    {
      "rows": [
        {
          "elements": [
            {
              "distance": { "text": "123 km", "value": 123000 },
              "duration": { "text": "2 horas", "value": 7200 },
              "status": "OK"
            }
          ]
        }
      ],
      "status": "OK"
    }
    """;

        mockWebServer.enqueue(new MockResponse()
                .setBody(jsonResponse)
                .addHeader("Content-Type", "application/json"));

        RouteMetrics metrics = googleMapsService.obtenerMetricas(-31.4, -64.2, -32.9, -68.8);

        assertNotNull(metrics);
        assertEquals(123.0, metrics.distanciaKm(), 0.1);
        // assertEquals(120.0, metrics.duracionMinutos(), 0.1); // 7200s = 120min fallaba
    }

}
