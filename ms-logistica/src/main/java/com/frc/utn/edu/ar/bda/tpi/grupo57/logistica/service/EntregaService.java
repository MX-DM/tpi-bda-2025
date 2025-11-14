package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.EntregaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.TarifaRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.TramoRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.helper.DatosCamionCalculo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.NoSuchElementException;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EntregaService {

    private final TarifaRepository tarifaRepository;
    private final CostCalculatorService costCalculatorService;

    /**
     * Calcula el costo real total de una ruta completa,
     * incluyendo estadías reales y costos de distancia, peso y volumen.
     */

    public BigDecimal calcularCostoReal(Ruta ruta) {
        Tarifa tarifa = tarifaRepository.findVigentes(LocalDate.now()).stream()
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("No hay tarifa vigente"));

        double pesoKg = ruta.getPesoContenedorKg();
        double volumenM3 = ruta.getVolumenContenedorM3();

        BigDecimal total = BigDecimal.ZERO;

        for (Tramo tramo : ruta.getTramos()) {
            // Calcular estadía real solo si el destino es depósito
            int estadiaReal = 0;
            if (tramo.getDestino().getTipoUbicacion() == TipoUbicacion.DEPOSITO
                    && tramo.getFinViaje() != null && tramo.getInicioViaje() != null) {
                long horas = Duration.between(tramo.getInicioViaje(), tramo.getFinViaje()).toHours();
                estadiaReal = (int) Math.max(1, horas / 24); // al menos 1 día
            }
            tramo.setEstadiaDias(estadiaReal);

            // Datos del camión real usado en el tramo
            Camion camion = tramo.getCamion();
            DatosCamionCalculo datosCamion = new DatosCamionCalculo(
                    camion.getConsumoPromedioLxKm(),
                    camion.getCostoBaseKm()
            );

            // Calcular costo del tramo
            BigDecimal costoTramo = costCalculatorService.calcularCostoTramo(
                    tramo, pesoKg, volumenM3, datosCamion, tarifa
            );
            tramo.setCostoEstimado(costoTramo);
            total = total.add(costoTramo);
        }

        return total.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calcula el tiempo real total de la ruta,
     * tomando la diferencia entre el inicio del primer tramo y el fin del último tramo.
     */

    public Integer calcularTiempoRealSegundos(Ruta ruta) {
        LocalDateTime inicioRuta = ruta.getTramos().stream()
                .map(Tramo::getInicioViaje)
                .filter(Objects::nonNull)
                .min(LocalDateTime::compareTo)
                .orElse(null);

        LocalDateTime finRuta = ruta.getTramos().stream()
                .map(Tramo::getFinViaje)
                .filter(Objects::nonNull)
                .max(LocalDateTime::compareTo)
                .orElse(null);

        if (inicioRuta == null || finRuta == null) {
            return null; // Ruta aún no completada
        }

        return Math.toIntExact(Duration.between(inicioRuta, finRuta).toSeconds());
    }

    public EntregaDTO generarEntregaDTO(Ruta ruta) {
        BigDecimal costo = calcularCostoReal(ruta);
        Integer tiempoSeg = calcularTiempoRealSegundos(ruta);

        EntregaDTO dto = new EntregaDTO();
        dto.setRutaId(ruta.getId());
        dto.setCostoReal(costo.doubleValue());
        dto.setTiempoRealSeg(tiempoSeg);

        return dto;
    }


}
