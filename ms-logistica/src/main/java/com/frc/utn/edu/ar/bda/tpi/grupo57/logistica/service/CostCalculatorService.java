package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service;


import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tarifa;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.TipoUbicacion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.helper.DatosCamionCalculo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CostCalculatorService {

    public BigDecimal calcularCostoTramo(Tramo tramo,
                                        Double pesoKg,
                                         Double volumenM3,
                                        DatosCamionCalculo camion,
                                        Tarifa tarifa) {

        Double distanciaKm = tramo.getDistanciaKm();
        Integer estadiaDias = tramo.getEstadiaDias() != null ? tramo.getEstadiaDias() : 0;

        BigDecimal dist = BigDecimal.valueOf(distanciaKm);
        BigDecimal peso = BigDecimal.valueOf(pesoKg);
        BigDecimal vol = BigDecimal.valueOf(volumenM3);

        // costo por km según peso y volumen
        BigDecimal costoKmPorPeso = BigDecimal.valueOf(tarifa.getPrecioKmPorKg()).multiply(peso);
        BigDecimal costoKmPorVol = BigDecimal.valueOf(tarifa.getPrecioKmPorM3()).multiply(vol);
        BigDecimal costoKmContenedor = costoKmPorPeso.add(costoKmPorVol);

        BigDecimal costoPorDist = costoKmContenedor.multiply(dist);

        // costo base del camión
        BigDecimal costoBaseKm = BigDecimal.valueOf(camion.costoBaseKm()).multiply(dist);

        // combustible
        BigDecimal costoCombustible = BigDecimal.valueOf(camion.consumoLxKm())
                .multiply(dist)
                .multiply(BigDecimal.valueOf(tarifa.getPrecioCombustibleLitro()));

        // costo por tramo fijo
        BigDecimal precioPorTramo = tarifa.getPrecioPorTramo() != null ?
                BigDecimal.valueOf(tarifa.getPrecioPorTramo()) :
                BigDecimal.ZERO;

        //  Costo de estadía — depende del depósito destino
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
}

