package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service;

// TruckSelectorService.java
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Camion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.repository.CamionRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service.helper.CamionAverages;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.OptionalDouble;

@Service
public class TruckSelectorService {

    private final CamionRepository camionRepository;

    public TruckSelectorService(CamionRepository camionRepository) {
        this.camionRepository = camionRepository;
    }

    public List<Camion> buscarCamionesElegibles(Double pesoKg, Double volumenM3) {
        return camionRepository.findByDisponibleTrueAndCapacidadPesoKgGreaterThanEqualAndCapacidadVolumenM3GreaterThanEqual(pesoKg, volumenM3);
    }

    public CamionAverages calcularPromedioCamiones(List<Camion> camiones) {
        if (camiones == null || camiones.isEmpty()) {
            throw new IllegalStateException("No hay camiones elegibles disponibles");
        }

        OptionalDouble avgConsumo = camiones.stream()
                .mapToDouble(c -> c.getConsumoPromedioLxKm() != null ? c.getConsumoPromedioLxKm() : 0.0)
                .average();

        OptionalDouble avgCostoBase = camiones.stream()
                .mapToDouble(c -> c.getCostoBaseKm() != null ? c.getCostoBaseKm() : 0.0)
                .average();

        return new CamionAverages(avgConsumo.orElse(0.0), avgCostoBase.orElse(0.0));
    }
}

