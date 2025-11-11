package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.GenerateRouteRequest;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.GoogleMapsService;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.RoutePlannerService;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.helper.RouteMetrics;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.UbicacionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;

@SpringBootTest
@Transactional
@ActiveProfiles("test") // 👈 Usa application-test.yml (H2)
class RoutePlannerServiceIntegrationTest {

    @MockBean
    private GoogleMapsService googleMapsService;

    @Autowired
    private RoutePlannerService routePlannerService;

    @Autowired
    private UbicacionRepository ubicacionRepo;

    @BeforeEach
    void setup() {
        ubicacionRepo.deleteAll();

        // Mock de Google Maps: devuelve distancia corta o larga según diferencia de latitud
        Mockito.when(googleMapsService.obtenerMetricas(anyDouble(), anyDouble(), anyDouble(), anyDouble()))
                .thenAnswer(invocation -> {
                    double lat1 = invocation.getArgument(0);
                    double lat2 = invocation.getArgument(2);
                    double diff = Math.abs(lat1 - lat2);
                    double distancia = diff > 1 ? 1200.0 : 100.0; // 1200km = ruta larga
                    double duracion = distancia / 1.2; // promedio 1.2 km/min
                    return new RouteMetrics(distancia, duracion);
                });
    }

    @Test
    void generarRutaSimple() {
        Ubicacion origen = ubicacionRepo.save(
                new Ubicacion(null, "Córdoba", null, -31.4, -64.2, "Origen", TipoUbicacion.CLIENTE, null)
        );
        Ubicacion destino = ubicacionRepo.save(
                new Ubicacion(null, "Carlos Paz", null, -31.7, -64.5, "Destino", TipoUbicacion.CLIENTE, null)
        );

        GenerateRouteRequest req = new GenerateRouteRequest();
        req.origenId = origen.getId();
        req.destinoId = destino.getId();
        req.pesoKg = 1000.0;
        req.volumenM3 = 3.0;

        Ruta ruta = routePlannerService.generarRutaConTramos(req);

        assertNotNull(ruta, "Ruta no debe ser nula");
        assertEquals(1, ruta.getTramos().size(), "Debe generarse un único tramo");
        assertTrue(ruta.getDistanciaTotalKm() > 0, "Distancia debe ser positiva");
        assertTrue(ruta.getTiempoEstimadoTotalMinutos() > 0, "Tiempo debe ser positivo");
    }

    @Test
    void generarRutaLargaConDepositoIntermedio() {
        Ubicacion origen = ubicacionRepo.save(
                new Ubicacion(null, "Córdoba", null, -31.4, -64.2, "Origen", TipoUbicacion.CLIENTE, null)
        );
        Ubicacion destino = ubicacionRepo.save(
                new Ubicacion(null, "Mendoza", null, -32.9, -68.8, "Destino", TipoUbicacion.CLIENTE, null)
        );

        Ubicacion deposito = ubicacionRepo.save(
                new Ubicacion(null, "Depósito Central", null, -32.0, -65.0, "Depósito", TipoUbicacion.DEPOSITO, BigDecimal.valueOf(100))
        );

        GenerateRouteRequest req = new GenerateRouteRequest();
        req.origenId = origen.getId();
        req.destinoId = destino.getId();
        req.pesoKg = 2000.0;
        req.volumenM3 = 10.0;

        Ruta ruta = routePlannerService.generarRutaConTramos(req);

        assertNotNull(ruta);
        assertTrue(ruta.getTramos().size() >= 2, "Debe haber al menos 2 tramos (uno intermedio)");
        assertTrue(ruta.getDistanciaTotalKm() > 800, "Debe superar el umbral de 800 km");
        assertTrue(
                ruta.getTramos().stream().anyMatch(t -> t.getDestino().getTipoUbicacion() == TipoUbicacion.DEPOSITO),
                "Debe incluir un depósito como destino intermedio"
        );
    }
}
