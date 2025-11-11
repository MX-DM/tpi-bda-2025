package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.CostEstimatorService;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.helper.CamionAverages;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CostEstimatorServiceTest {

    private final CostEstimatorService service = new CostEstimatorService();

    @Test
    void testEstimarCostoTramo() {
        // --- Tarifa general ---
        Tarifa tarifa = new Tarifa();
        tarifa.setPrecioKmPorKg(0.05);
        tarifa.setPrecioKmPorM3(0.03);
        tarifa.setPrecioCombustibleLitro(1.2);
        tarifa.setPrecioPorTramo(50.0);

        // --- Camión promedio ---
        CamionAverages avg = new CamionAverages(0.3, 2.0);

        // --- Ubicaciones ---
        Ubicacion origen = new Ubicacion();
        origen.setTipoUbicacion(TipoUbicacion.CLIENTE);

        Ubicacion destino = new Ubicacion();
        destino.setTipoUbicacion(TipoUbicacion.DEPOSITO);
        destino.setCostoEstadiaDia(new BigDecimal("100")); // 💰 costo por día

        // --- Tramo ---
        Tramo tramo = new Tramo();
        tramo.setOrigen(origen);
        tramo.setDestino(destino);
        tramo.setDistanciaKm(500.0);
        tramo.setEstadiaDias(1); // 1 día de estadía
        tramo.setTiempoEstimadoMinutos(600);

        // --- Cálculo ---
        BigDecimal costo = service.estimarCostoTramo(tramo, 1000.0, 10.0, avg, tarifa);

        // --- Verificación ---
        assertTrue(costo.compareTo(BigDecimal.ZERO) > 0, "El costo total debe ser positivo");
    }
}
