package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service;


import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tarifa;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.TipoUbicacion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service.helper.CamionAverages;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class CostEstimatorService {

    public BigDecimal estimarCostoTramo(Tramo tramo,
                                        double pesoKg,
                                        double volumenM3,
                                        CamionAverages truckAvg,
                                        Tarifa tarifa) {

        double distanciaKm = tramo.getDistanciaKm();
        int estadiaDias = tramo.getEstadiaDias() != null ? tramo.getEstadiaDias() : 0;

        BigDecimal dist = BigDecimal.valueOf(distanciaKm);
        BigDecimal peso = BigDecimal.valueOf(pesoKg);
        BigDecimal vol = BigDecimal.valueOf(volumenM3);

        // costo por km según peso y volumen
        BigDecimal costoKmPorPeso = BigDecimal.valueOf(tarifa.getPrecioKmPorKg()).multiply(peso);
        BigDecimal costoKmPorVol = BigDecimal.valueOf(tarifa.getPrecioKmPorM3()).multiply(vol);
        BigDecimal costoKmContenedor = costoKmPorPeso.add(costoKmPorVol);

        BigDecimal costoPorDist = costoKmContenedor.multiply(dist);

        // costo base del camión
        BigDecimal costoBaseKm = BigDecimal.valueOf(truckAvg.getAvgCostoBaseKm()).multiply(dist);

        // combustible
        BigDecimal costoCombustible = BigDecimal.valueOf(truckAvg.getAvgConsumoLxKm())
                .multiply(dist)
                .multiply(BigDecimal.valueOf(tarifa.getPrecioCombustibleLitro()));

        // costo por tramo fijo
        BigDecimal precioPorTramo = tarifa.getPrecioPorTramo() != null ?
                BigDecimal.valueOf(tarifa.getPrecioPorTramo()) :
                BigDecimal.ZERO;

        // 💰 Costo de estadía — depende del depósito destino
        BigDecimal costoEstadia = BigDecimal.ZERO;
        if (tramo.getDestino().getTipoUbicacion() == TipoUbicacion.DEPOSITO
                && tramo.getDestino().getCostoEstadiaDia() != null) {
            costoEstadia = tramo.getDestino().getCostoEstadiaDia()
                    .multiply(BigDecimal.valueOf(estadiaDias));
        }

        return costoPorDist
                .add(costoBaseKm)
                .add(costoCombustible)
                .add(precioPorTramo)
                .add(costoEstadia)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal estimarCostoRuta(List<Tramo> tramos,
                                       double pesoKg, double volumenM3,
                                       CamionAverages truckAvg, Tarifa tarifa) {

        BigDecimal suma = BigDecimal.ZERO;
        for (Tramo t : tramos) {
            int estadia = t.getEstadiaDias() != null ? t.getEstadiaDias() : 0;
            BigDecimal costo = estimarCostoTramo(t, pesoKg, volumenM3, truckAvg, tarifa);
            suma = suma.add(costo);
        }
        return suma.setScale(2, RoundingMode.HALF_UP);
    }
}

