package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.config;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
@RequiredArgsConstructor
public class DatabaseInitializer implements CommandLineRunner {

    private final CamionRepository camionRepo;
    private final CiudadRepository ciudadRepo;
    private final UbicacionRepository ubicacionRepo;
    private final TarifaRepository tarifaRepo;
    private final TransportistaRepository transportistaRepo;

    @Override
    public void run(String... args) throws Exception {

        if (!camionRepo.findAll().isEmpty()) {
            System.out.println(">>> Datos ya inicializados. Saltando...");
            return;
        }

        System.out.println(">>> Inicializando Base de Datos...");

        // =======================
        // 1. CIUDADES
        // =======================
        Ciudad caba = ciudadRepo.save(new Ciudad(null, "CABA", "Buenos Aires", "Argentina"));
        Ciudad bahiaBlanca = ciudadRepo.save(new Ciudad(null, "Bahia Blanca", "Buenos Aires", "Argentina"));
        Ciudad cordoba = ciudadRepo.save(new Ciudad(null, "Córdoba Capital", "Córdoba", "Argentina"));
        Ciudad rioCuarto = ciudadRepo.save(new Ciudad(null, "Rio Cuarto", "Córdoba", "Argentina"));
        Ciudad rosario = ciudadRepo.save(new Ciudad(null, "Rosario", "Santa Fe", "Argentina"));
        Ciudad rafaela = ciudadRepo.save(new Ciudad(null, "Rafaela", "Santa Fe", "Argentina"));

        // =======================
        // 2. CAMIONES
        // =======================
        Camion c1 = new Camion();
        c1.setDominio("AA123BB");
        c1.setDisponible(true);
        c1.setCapacidadPesoKg(15000.0);
        c1.setCapacidadVolumenM3(60.0);
        c1.setCostoBaseKm(50.0);
        c1.setConsumoPromedioLxKm(0.35);
        camionRepo.save(c1);

        Camion c2 = new Camion();
        c2.setDominio("AC456CD");
        c2.setDisponible(true);
        c2.setCapacidadPesoKg(18000.0);
        c2.setCapacidadVolumenM3(70.0);
        c2.setCostoBaseKm(55.0);
        c2.setConsumoPromedioLxKm(0.38);
        camionRepo.save(c2);

        Camion c3 = new Camion();
        c3.setDominio("AE789EF");
        c3.setDisponible(true);
        c3.setCapacidadPesoKg(20000.0);
        c3.setCapacidadVolumenM3(80.0);
        c3.setCostoBaseKm(60.0);
        c3.setConsumoPromedioLxKm(0.40);
        camionRepo.save(c3);

        // =======================
        // 3. TRANSPORTISTAS
        // =======================
        transportistaRepo.save(new Transportista(null, "Juan", "Pérez", "1133445566", "CCC", null));
        transportistaRepo.save(new Transportista(null, "María", "González", "1122334455", "BBB", null));
        transportistaRepo.save(new Transportista(null, "Carlos", "Díaz", "1166778899", "AAA", null));

        // =======================
        // 4. TARIFAS
        // =======================
        tarifaRepo.save(new Tarifa(null, 900.0, 1.5, 2.2,
                LocalDate.now().minusDays(10),
                LocalDate.now().plusMonths(1),
                850.0));

        tarifaRepo.save(new Tarifa(null, 950.0, 1.6, 2.4,
                LocalDate.now().minusMonths(1),
                LocalDate.now().plusMonths(2),
                900.0));

        tarifaRepo.save(new Tarifa(null, 1000.0, 1.8, 2.6,
                LocalDate.now().minusMonths(2),
                LocalDate.now().plusMonths(3),
                1000.0));

        // =======================
        // 5. UBICACIONES (Depósitos)
        // =======================

        // Córdoba
        ubicacionRepo.save(new Ubicacion(null,
                "Tristán Burgos 479", rioCuarto,
                -31.4268, -64.1916,
                "Depósito Rio Cuarto",
                TipoUbicacion.DEPOSITO,
                new BigDecimal("2500")));

        ubicacionRepo.save(new Ubicacion(null,
                "Av Japon 2270, Córdoba", cordoba,
                -31.3346, -64.2021,
                "Depósito Córdoba",
                TipoUbicacion.DEPOSITO,
                new BigDecimal("2600")));

        // Santa Fe
        ubicacionRepo.save(new Ubicacion(null,
                "Cochabamba 999, Rosario", rosario,
                -32.9587, -60.6393,
                "Depósito Rosario",
                TipoUbicacion.DEPOSITO,
                new BigDecimal("2400")));

        ubicacionRepo.save(new Ubicacion(null,
                "Falucho 1113, Rafaela", rafaela,
                -31.2552, -61.5048,
                "Depósito Rafaela",
                TipoUbicacion.DEPOSITO,
                new BigDecimal("2450")));

        // Provincia de Bs As
        ubicacionRepo.save(new Ubicacion(null,
                "Av. Calchaquí 5500, Quilmes", caba,
                -34.7715, -58.2669,
                "Depósito CABA",
                TipoUbicacion.DEPOSITO,
                new BigDecimal("2700")));

        ubicacionRepo.save(new Ubicacion(null,
                "Daniel de Solier 1614", bahiaBlanca,
                -38.7592, -62.2831,
                "Depósito Bahia Blanca",
                TipoUbicacion.DEPOSITO,
                new BigDecimal("2800")));

        System.out.println(">>> Base inicial cargada correctamente.");
    }
}
