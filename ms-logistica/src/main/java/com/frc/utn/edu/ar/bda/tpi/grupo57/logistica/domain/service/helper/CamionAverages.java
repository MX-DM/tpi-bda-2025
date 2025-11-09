package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service.helper;

// CamionAverages.java

import java.math.BigDecimal;

public class CamionAverages {
    private final double avgConsumoLxKm;
    private final double avgCostoBaseKm;

    public CamionAverages(double avgConsumoLxKm, double avgCostoBaseKm) {
        this.avgConsumoLxKm = avgConsumoLxKm;
        this.avgCostoBaseKm = avgCostoBaseKm;
    }

    public double getAvgConsumoLxKm() { return avgConsumoLxKm; }
    public double getAvgCostoBaseKm() { return avgCostoBaseKm; }
}
