package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.client.LogisticaApiClient;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.exception.AccesoNoAutorizado;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.exception.CambioDeEstadoInvalidoException;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.exception.NoAplicaException;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security.SolicitudSecurity;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final ClienteService clienteService;
    private final ContenedorService contenedorService;
    private final EstadoSolicitudService estadoSolicitudService;
    private final EstadoContenedorService estadoContenedorService;
    private final LogisticaApiClient logisticaApiClient;
    private final ClienteRepository clienteRepository;

    /**
     * Crea una nueva solicitud con estado inicial "EnBorrador".
     */
    public SolicitudCreadaDTO crearSolicitud(SolicitudCreacionDTO solicitudCreacion) {
        Cliente cliente = new Cliente();
        cliente.setApellido(solicitudCreacion.getCliente().getApellido());
        cliente.setNombre(solicitudCreacion.getCliente().getNombre());
        cliente.setTelefono(solicitudCreacion.getCliente().getTelefono());
        if (solicitudCreacion.getCliente().getClienteId() != null) cliente.setClienteId(solicitudCreacion.getCliente().getClienteId());
        // Persistir cliente si no existía
        cliente = clienteService.obtenerOCrear(cliente);

        Contenedor contenedor = new Contenedor();
        contenedor.setEstadoContenedor(estadoContenedorService.obtenerPorNombre(EstadoContenedor.EnBorrador));
        contenedor.setPesoKg(solicitudCreacion.getContenedor().getPesoKg());
        contenedor.setVolumenM3(solicitudCreacion.getContenedor().getVolumenM3());
        // Persistir contenedor (nunca existe previamente)
        contenedor = contenedorService.obtenerOCrear(contenedor);


        // Limpio si había ID en las ubicaciones porque creo nuevas
        solicitudCreacion.getOrigen().setUbicacionId(null);
        solicitudCreacion.getDestino().setUbicacionId(null);
        solicitudCreacion.getOrigen().setTipoUbicacion("CLIENTE");
        solicitudCreacion.getDestino().setTipoUbicacion("CLIENTE");

        // Creo las ubicaciones y guardo sus ID posteriormente
        UbicacionDTO origen = logisticaApiClient.crearUbicacion(solicitudCreacion.getOrigen());
        UbicacionDTO destino = logisticaApiClient.crearUbicacion(solicitudCreacion.getDestino());

        Solicitud solicitud = new Solicitud();
        solicitud.setEstadoSolicitud(estadoSolicitudService.obtenerPorNombre(EstadoSolicitud.EnBorrador));
        solicitud.setCliente(cliente);
        solicitud.setUbicacionOrigenId(origen.getUbicacionId());
        solicitud.setUbicacionDestinoId(destino.getUbicacionId());
        solicitud.setFechaCreacion(LocalDateTime.now());
        solicitud.setContenedor(contenedor);

        Solicitud nuevaSolicitud = solicitudRepository.save(solicitud);
        return convertirSolicitudEnSolicitudDTO(nuevaSolicitud);
    }

    /**
     * Cambia el estado de una solicitud existente.
     */
    public Solicitud cambiarEstado(Long solicitudId, String nuevoEstadoNombre) {
        Solicitud solicitud = solicitudRepository.findById(solicitudId)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada"));

        EstadoSolicitud nuevoEstado = estadoSolicitudService.obtenerPorNombre(nuevoEstadoNombre);

        solicitud.setEstadoSolicitud(nuevoEstado);

        return solicitudRepository.save(solicitud);
    }

    /**
     * Listar solicitudes, con filtros opcionales por cliente o estado.
     */
    @Transactional(readOnly = true)
    public List<SolicitudCreadaDTO> listarSolicitudes(Optional<Long> clienteId, Optional<String> estadoNombre) {
        List<Solicitud> solicitudes = new ArrayList<>();
        if (clienteId.isPresent()) {
            solicitudes = solicitudRepository.findByClienteClienteId(clienteId.get());
        } else if (estadoNombre.isPresent()) {
            solicitudes = solicitudRepository.findByEstadoSolicitud_Nombre(estadoNombre.get());
        } else {
            solicitudes = solicitudRepository.findAll();
        }
        List<SolicitudCreadaDTO> dtos = new ArrayList<>();

        for (Solicitud solicitud : solicitudes) {
            dtos.add(convertirSolicitudEnSolicitudDTO(solicitud));
        }

        return dtos;
    }

    @Transactional(readOnly = true)
    public Solicitud obtenerPorId(Long id) {
        return solicitudRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada"));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!solicitudRepository.existsById(id)) {
            throw new EntityNotFoundException("Solicitud no encontrada");
        }
        solicitudRepository.deleteById(id);
    }
    public SolicitudCreadaDTO obtenerSolicitudDetallada(Long id) {
        Solicitud solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada"));

        return convertirSolicitudEnSolicitudDTO(solicitud);
    }

    private SolicitudCreadaDTO convertirSolicitudEnSolicitudDTO(Solicitud solicitud) {
        Contenedor contenedor = solicitud.getContenedor();

        ContenedorDetalleDTO contenedorDTO = contenedorService.obtenerContenedorConHistorial(contenedor.getContenedorId());
        ClienteDTO clienteDTO = clienteService.convertirEnClienteDTO(solicitud.getCliente());
        SolicitudCreadaDTO solicitudDto = new SolicitudCreadaDTO();
        solicitudDto.setCliente(clienteDTO);
        solicitudDto.setSolicitudId(solicitud.getSolicitudId());
        solicitudDto.setEstadoSolicitud(solicitud.getEstadoSolicitud().getNombre());
        solicitudDto.setContenedor(contenedorDTO);

        return solicitudDto;
    }

    @Transactional
    public SolicitudCreadaDTO modificarSolicitudEnBorrador(SolicitudCreacionDTO dto, Long idSolicitud) {
        Solicitud solicitud = solicitudRepository.findById(idSolicitud)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada"));

        if (!solicitud.getEstadoSolicitud().getNombre().equalsIgnoreCase(EstadoSolicitud.EnBorrador)) {
            throw new IllegalStateException("Solo se pueden modificar solicitudes en estado EnBorrador");
        }

        if(dto.getNotas() != null) solicitud.setNotas(dto.getNotas());

        if (dto.getDestino() != null) {
            logisticaApiClient.modificarUbicacion(solicitud.getUbicacionDestinoId(), dto.getDestino());
        }
        if (dto.getOrigen() != null) {
            logisticaApiClient.modificarUbicacion(solicitud.getUbicacionOrigenId(), dto.getOrigen());
        }

        if (dto.getContenedor() != null) {
            solicitud.getContenedor().setVolumenM3(dto.getContenedor().getVolumenM3());
            solicitud.getContenedor().setPesoKg(dto.getContenedor().getPesoKg());
        }

        solicitudRepository.save(solicitud);

        return convertirSolicitudEnSolicitudDTO(solicitud);
    }

    @Transactional
    public SolicitudDetalladaDTO programarSolicitud(Long idSolicitud) {
        Solicitud solicitud = solicitudRepository.findById(idSolicitud)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada"));

        if (!solicitud.getEstadoSolicitud().getNombre().equalsIgnoreCase(EstadoSolicitud.EnBorrador)) {
            throw new IllegalStateException("Solo se pueden programar solicitudes en estado EnBorrador");
        }

        /*
            Acá mando a creación de la ruta y recibo el ID.
            Falta agregar que la ruta devuelva costos y tiempos estimados
            por lo que debo mandar también datos del contenedor.
        */
        CreacionRutaDTO creacionRutaDTO = logisticaApiClient.crearRuta(solicitud.getUbicacionOrigenId(), solicitud.getUbicacionDestinoId(), solicitud.getContenedor().getPesoKg(), solicitud.getContenedor().getVolumenM3());

        RutaDTO ruta = creacionRutaDTO.getRutaDTO();
        System.out.println(ruta.getRutaId());
        solicitud.setRutaId(ruta.getRutaId());

        solicitud.setCostoEstimado(creacionRutaDTO.getCostoEstimado());
        solicitud.setFechaHoraInicio(LocalDateTime.now());
        solicitud.setFechaHoraFinEstimada(tiempoEstimadoAFechaHoraEstimada(creacionRutaDTO.getTiempoEstimado()));
        solicitud.setTiempoEstimadoSegundos(creacionRutaDTO.getTiempoEstimado());

        EstadoContenedor estadoContenedor = estadoContenedorService.obtenerPorNombre(EstadoContenedor.EnEspera);
        EstadoSolicitud estadoSolicitud = estadoSolicitudService.obtenerPorNombre(EstadoSolicitud.Programada);

        Solicitud solicitudActualizada = actualizarEstadoSolicitud(solicitud, estadoSolicitud, estadoContenedor);

        return convertirSolicitudEnSolicitudDetalladaDTO(solicitudActualizada, ruta);
    }

    private SolicitudDetalladaDTO convertirSolicitudEnSolicitudDetalladaDTO(Solicitud solicitud, RutaDTO ruta) {
        Contenedor contenedor = solicitud.getContenedor();

        ContenedorDetalleDTO contenedorDTO = contenedorService.obtenerContenedorConHistorial(contenedor.getContenedorId());

        List<UbicacionDTO> ubicaciones = logisticaApiClient.getUbicaciones(solicitud.getUbicacionOrigenId(), solicitud.getUbicacionDestinoId());

        ClienteDTO clienteDTO = clienteService.convertirEnClienteDTO(solicitud.getCliente());

        SolicitudDetalladaDTO solicitudDto = new SolicitudDetalladaDTO();
        solicitudDto.setCliente(clienteDTO);
        solicitudDto.setSolicitudId(solicitud.getSolicitudId());
        solicitudDto.setRutaDTO(ruta);
        solicitudDto.setContenedor(contenedorDTO);
        solicitudDto.setOrigenDTO(ubicaciones.getFirst());
        solicitudDto.setDestinoDTO(ubicaciones.getLast());
        solicitudDto.setEstado(solicitud.getEstadoSolicitud().getNombre());

        return solicitudDto;
    }

    private LocalDateTime tiempoEstimadoAFechaHoraEstimada(Integer tiempoEstimado) {
        return LocalDateTime.now().plusSeconds(tiempoEstimado);
    }

    private Solicitud obtenerSolicitudPorRutaId(Long rutaId) {
        Solicitud solicitud = solicitudRepository.findByRutaId(rutaId);
        if (solicitud == null) {
            throw new EntityNotFoundException("No existe tal 0RUTA asociada a una SOLICITUD");
        }
        return solicitud;
    }

    @Transactional
    public void enTransitoSolicitud(Long rutaId) {
        EstadoSolicitud estadoSolicitud = estadoSolicitudService.obtenerPorNombre(EstadoSolicitud.EnTransito);
        EstadoContenedor estadoContenedor = estadoContenedorService.obtenerPorNombre(EstadoContenedor.EnTransito);

        Solicitud solicitud = obtenerSolicitudPorRutaId(rutaId);

        actualizarEstadoSolicitud(solicitud, estadoSolicitud, estadoContenedor);
    }

    private Solicitud actualizarEstadoSolicitud(Solicitud solicitud, EstadoSolicitud estadoSolicitud, EstadoContenedor estadoContenedor) {
        if(!solicitud.getEstadoSolicitud().puedeAvanzarA(estadoSolicitud)) {
            // checkear si el cambio de estado es válido
            throw new CambioDeEstadoInvalidoException("El cambio de estado de la solicitud de '"+ solicitud.getEstadoSolicitud().getNombre() + "' a '" + estadoSolicitud.getNombre() + "' es inválido.");
        };
        solicitud.setEstadoSolicitud(estadoSolicitud);

        solicitud.getContenedor().setEstadoContenedor(estadoContenedor);
        // CONTROLAR
        contenedorService.agregarHistorialAContenedor(solicitud.getContenedor(), estadoContenedor);

        return solicitudRepository.save(solicitud);
    }

    @Transactional
    public void contenedorDeSolicitudEnDeposito(Long rutaId) {
        EstadoContenedor estadoContenedor = estadoContenedorService.obtenerPorNombre(EstadoContenedor.EnDeposito);
        actualizarEstadoContenedor(rutaId, estadoContenedor);
    }

    @Transactional
    public void entregarSolicitud(Long rutaId, EntregaDTO entrega) {
        if(!Objects.equals(rutaId, entrega.getRutaId())) throw new NoAplicaException("IDs de rutas inconsistentes");

        EstadoSolicitud estadoSolicitud = estadoSolicitudService.obtenerPorNombre(EstadoSolicitud.Entregada);
        EstadoContenedor estadoContenedor = estadoContenedorService.obtenerPorNombre(EstadoContenedor.Entregado);
        Solicitud solicitud = obtenerSolicitudPorRutaId(rutaId);
        solicitud.setCostoReal(entrega.getCostoReal());
        solicitud.setFechaHoraFin(LocalDateTime.now());
        solicitud.setTiempoRealSegundos(entrega.getTiempoReal());

        actualizarEstadoSolicitud(solicitud, estadoSolicitud, estadoContenedor);
    }

    private Solicitud actualizarEstadoContenedor(Long rutaId, EstadoContenedor estadoContenedor) {
        Solicitud solicitud = obtenerSolicitudPorRutaId(rutaId);

        solicitud.getContenedor().setEstadoContenedor(estadoContenedor);
        contenedorService.agregarHistorialAContenedor(solicitud.getContenedor(), estadoContenedor);

        return solicitudRepository.save(solicitud);
    }

    @Transactional
    public void contenedorDeSolicitudEnTransito(Long rutaId) {
        EstadoContenedor estadoContenedor = estadoContenedorService.obtenerPorNombre(EstadoContenedor.EnTransito);
        actualizarEstadoContenedor(rutaId, estadoContenedor);
    }

    @Transactional
    public void cancelarSolicitud(Long rutaId) {
        EstadoSolicitud estadoSolicitud = estadoSolicitudService.obtenerPorNombre(EstadoSolicitud.Cancelada);
        EstadoContenedor estadoContenedor = estadoContenedorService.obtenerPorNombre(EstadoContenedor.Cancelado);

        Solicitud solicitud = obtenerSolicitudPorRutaId(rutaId);

        actualizarEstadoSolicitud(solicitud, estadoSolicitud, estadoContenedor);
    }

    public boolean estaEnBorradorLaSolicitudDelContenedor(Long contenedorId){
        Solicitud solicitud = solicitudRepository.findByContenedorContenedorId(contenedorId);
        if (solicitud == null) {
            return false;
        }
        return solicitud.getEstadoSolicitud().getNombre().equals(EstadoSolicitud.EnBorrador);
    }

    public void puedeCrearSolicitud(SolicitudCreacionDTO solicitudCreacion, Authentication authentication) {
        SolicitudSecurity security = new SolicitudSecurity(solicitudRepository, clienteRepository);

        if(!security.puedeCrearSolicitud(solicitudCreacion, authentication)){
            throw new AccesoNoAutorizado("No puede acceder a esos datos");
        }
    }

    public void isOwner(Long solicitudId, Authentication authentication) {
        SolicitudSecurity security = new SolicitudSecurity(solicitudRepository, clienteRepository);

        if(!security.isOwner(solicitudId, authentication)){
            throw new AccesoNoAutorizado("No puede acceder a esos datos");
        }
    }
}
