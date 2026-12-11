package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.GenerateRouteRequest;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.helper.DatosCamionCalculo;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.helper.RouteMetrics;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class RoutePlannerService {

    private final UbicacionRepository ubicacionRepo;
    private final GoogleMapsService googleMapsService;
    private final TruckSelectorService truckSelectorService;
    private final CostCalculatorService costCalculatorService;
    private final TarifaRepository tarifaRepository;
    private final RutaRepository rutaRepository;
    private final TramoRepository tramoRepository;
    private final CamionRepository camionRepository;

    @Value("${logistica.maxDistanciaSinParadaKm:800}")
    private double maxDistanciaSinParadaKm;

    @Value("${logistica.busquedaDepositoRadioKm:150}")
    private double busquedaDepositoRadioKm;

    @Value("${logistica.maxDepositosConsiderados:5}")
    private int maxDepositosConsiderados;

    @Transactional
    public Ruta generarRutaConTramos(GenerateRouteRequest req) {
        System.out.println("Generar ruta con tramos");
        Ubicacion origen = ubicacionRepo.findById(req.origenId)
                .orElseThrow(() -> new NoSuchElementException("Origen no encontrado"));
        Ubicacion destino = ubicacionRepo.findById(req.destinoId)
                .orElseThrow(() -> new NoSuchElementException("Destino no encontrado"));

        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------");

        // obtener tarifa vigente
        Tarifa tarifa = tarifaRepository.findVigentes(LocalDate.now()).stream()
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No hay tarifa vigente"));

        System.out.println(tarifa);
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------");

        // camiones elegibles y promedios
        List<Camion> camionesElegibles = truckSelectorService.buscarCamionesElegibles(
                Optional.ofNullable(req.pesoKg).orElse(0.0),
                Optional.ofNullable(req.volumenM3).orElse(0.0)
        );

        // distancia total con Google Distance Matrix
        RouteMetrics totalMetrics = googleMapsService.obtenerMetricas(
                origen.getLatitud(), origen.getLongitud(),
                destino.getLatitud(), destino.getLongitud()
        );

        Ruta ruta = new Ruta();
        ruta.setCantidadTramos(0);
        ruta.setCantidadDepositos(0);
        ruta.setDistanciaTotalKm(totalMetrics.distanciaKm());
        ruta = rutaRepository.save(ruta);


        // Comenzar a generar los tramos

        List<Tramo> tramosGenerados = new ArrayList<>();

        // Fecha de inicio estimada inicial
        LocalDateTime fechaInicioEstimada = LocalDateTime.now();

        // Origen - Destino directo
        if (totalMetrics.distanciaKm() <= maxDistanciaSinParadaKm) {
            Tramo tramo = crearTramo(origen, destino, totalMetrics, fechaInicioEstimada);
            tramo.setRuta(ruta);
            tramoRepository.save(tramo);
            tramosGenerados.add(tramo);
        } else {
            // Paso por depositos
            Ubicacion puntoActual = origen;
            int iter = 0;
            while (true) {
                iter++;
                if (iter > 50) throw new IllegalStateException("No se pudo generar ruta: demasiadas iteraciones");

                RouteMetrics segMetrics = googleMapsService.obtenerMetricas(
                        puntoActual.getLatitud(), puntoActual.getLongitud(),
                        destino.getLatitud(), destino.getLongitud()
                );

                if (segMetrics.distanciaKm() <= maxDistanciaSinParadaKm) {
                    Tramo tramo = crearTramo(puntoActual, destino, segMetrics, fechaInicioEstimada);
                    tramo.setRuta(ruta);
                    tramoRepository.save(tramo);
                    tramosGenerados.add(tramo);
                    break;
                }

                // Buscar depósitos cercanos
                List<Ubicacion> depositos = ubicacionRepo.findDepositosCercanos(
                        puntoActual.getLatitud(), puntoActual.getLongitud(),
                        busquedaDepositoRadioKm, maxDepositosConsiderados
                );

                // Si no hay deposito adecuado, se crea un waypoint para seguir avanzando hasta que haya un deposito adecuado
                Ubicacion elegido = seleccionarDepositoMasAdecuado(depositos, puntoActual, destino);
                if (elegido == null) {
                    Ubicacion waypoint = crearWaypointIntermedio(puntoActual, destino, maxDistanciaSinParadaKm);
                    waypoint = ubicacionRepo.save(waypoint);
                    elegido = waypoint;
                }

                RouteMetrics tramoMetrics = googleMapsService.obtenerMetricas(
                        puntoActual.getLatitud(), puntoActual.getLongitud(),
                        elegido.getLatitud(), elegido.getLongitud()
                );

                Tramo tramo = crearTramo(puntoActual, elegido, tramoMetrics, fechaInicioEstimada);
                tramo.setRuta(ruta);
                tramoRepository.save(tramo);
                tramosGenerados.add(tramo);

                // Actualizar inicio del siguiente tramo
                fechaInicioEstimada = tramo.getFechaHoraFinEstimada();

                puntoActual = elegido;
            }
        }


        // Calculos de costos y tiempos estimados

        int tiempoTotalMin = 0;
        BigDecimal costoTotal = BigDecimal.ZERO;

        DatosCamionCalculo avg = truckSelectorService.calcularPromedioCamiones(camionesElegibles);

        for (Tramo t : tramosGenerados) {

            BigDecimal costo = costCalculatorService.calcularCostoTramo(
                    t,
                    Optional.ofNullable(req.pesoKg).orElse(0.0),
                    Optional.ofNullable(req.volumenM3).orElse(0.0),
                    avg,
                    tarifa
            );
            t.setCostoEstimado(costo);
            tramoRepository.save(t);

            int estadia = t.getEstadiaDias() != null ? t.getEstadiaDias() : 0;

            tiempoTotalMin += Optional.of(t.getTiempoEstimadoSeg() / 60).orElse(0) + (estadia * 12 * 60);
            costoTotal = costoTotal.add(costo);
        }

        Integer cantidadDepositos = 0;
        for (Tramo t : tramosGenerados) {
            if(t.getOrigen().getTipoUbicacion().equals(TipoUbicacion.DEPOSITO)){
                cantidadDepositos++;
            }
        }

        ruta.setTramos(tramosGenerados);
        ruta.setDistanciaTotalKm(totalMetrics.distanciaKm());
        ruta.setTiempoEstimadoTotalMinutos(tiempoTotalMin);
        ruta.setCostoEstimadoTotal(costoTotal);
        ruta.setCantidadTramos(tramosGenerados.size());
        ruta.setCantidadDepositos(cantidadDepositos);
        ruta.setPesoContenedorKg(req.pesoKg);
        ruta.setVolumenContenedorM3(req.volumenM3);
        return rutaRepository.save(ruta);
    }


    @Transactional(readOnly = true)
    public Ruta obtenerRutaPorId(Long id) {
        return rutaRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Ruta no encontrada con id: " + id));
    }

    public Ubicacion obtenerUbicacionActual(Long rutaId) {
        return tramoRepository.findTramoActualByRutaId(rutaId)
                .map(Tramo::getOrigen)   // ubicación actual
                .orElseThrow(() -> new NoSuchElementException("No se encontró tramo actual para la ruta " + rutaId));
    }


    // -------------------------------------------------------------------------

    private Tramo crearTramo(Ubicacion origen, Ubicacion destino, RouteMetrics metrics, LocalDateTime fechaInicioEstimada) {
        Tramo tramo = new Tramo();
        tramo.setOrigen(origen);
        tramo.setDestino(destino);
        tramo.setDistanciaKm(metrics.distanciaKm());
        tramo.setTiempoEstimadoSeg(metrics.duracionSeg());
        tramo.setFechaHoraInicioEstimada(fechaInicioEstimada);
        tramo.setEstadiaDias(destino.getTipoUbicacion() == TipoUbicacion.DEPOSITO ? 1 : 0);
        tramo.setEstado(EstadoTramo.SIN_ASIGNAR);

        // Calcular fecha fin estimada
        LocalDateTime fechaFinEstimada = fechaInicioEstimada
                .plusSeconds(tramo.getTiempoEstimadoSeg())
                .plusDays(tramo.getEstadiaDias() != null ? tramo.getEstadiaDias() : 0);
        tramo.setFechaHoraFinEstimada(fechaFinEstimada);

        boolean origenDeposito = origen.getTipoUbicacion() == TipoUbicacion.DEPOSITO;
        boolean destinoDeposito = destino.getTipoUbicacion() == TipoUbicacion.DEPOSITO;

        if (!origenDeposito && !destinoDeposito)
            tramo.setTipoTramo(TipoTramo.ORIGEN_DESTINO);
        else if (!origenDeposito)
            tramo.setTipoTramo(TipoTramo.ORIGEN_DEPOSITO);
        else if (destinoDeposito)
            tramo.setTipoTramo(TipoTramo.DEPOSITO_DEPOSITO);
        else
            tramo.setTipoTramo(TipoTramo.DEPOSITO_DESTINO);

        return tramo;
    }


    private Ubicacion seleccionarDepositoMasAdecuado(List<Ubicacion> depositos, Ubicacion desde, Ubicacion destino) {
        if (depositos == null || depositos.isEmpty()) return null;
        double distDirect = distanciaEuclideaKm(desde.getLatitud(), desde.getLongitud(),
                destino.getLatitud(), destino.getLongitud());
        Ubicacion best = null;
        double bestPenalty = Double.POSITIVE_INFINITY;
        for (Ubicacion d : depositos) {
            double a = distanciaEuclideaKm(desde.getLatitud(), desde.getLongitud(), d.getLatitud(), d.getLongitud());
            double b = distanciaEuclideaKm(d.getLatitud(), d.getLongitud(), destino.getLatitud(), destino.getLongitud());
            double penalty = (a + b) - distDirect;
            if (penalty < bestPenalty) {
                bestPenalty = penalty;
                best = d;
            }
        }
        return best;
    }

    private double distanciaEuclideaKm(double lat1, double lng1, double lat2, double lng2) {
        double r = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon/2) * Math.sin(dLon/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        return r * c;
    }

    private Ubicacion crearWaypointIntermedio(Ubicacion desde, Ubicacion destino, double distanciaAvanceKm) {
        double totalKm = distanciaEuclideaKm(desde.getLatitud(), desde.getLongitud(), destino.getLatitud(), destino.getLongitud());
        double frac = Math.min(0.5, distanciaAvanceKm / Math.max(totalKm, 1.0));
        double lat = desde.getLatitud() + (destino.getLatitud() - desde.getLatitud()) * frac;
        double lng = desde.getLongitud() + (destino.getLongitud() - desde.getLongitud()) * frac;
        Ubicacion w = new Ubicacion();
        w.setDireccion("WAYPOINT");
        w.setCiudad(desde.getCiudad());
        w.setLatitud(lat);
        w.setLongitud(lng);
        w.setTipoUbicacion(TipoUbicacion.DEPOSITO);
        return w;
    }
}
