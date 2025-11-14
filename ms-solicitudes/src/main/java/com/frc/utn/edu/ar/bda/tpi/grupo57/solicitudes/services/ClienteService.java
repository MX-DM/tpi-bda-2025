package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.ClienteDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Cliente;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.exception.AccesoNoAutorizado;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.exception.NoAplicaException;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.ClienteRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security.ClienteSecurity;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente obtenerOCrear(Cliente cliente) {
        if (cliente.getClienteId() == null) {
            return clienteRepository.save(cliente);
        }
        // si tiene ID, uso el flujo normal
        return clienteRepository.findById(cliente.getClienteId())
                .orElseGet(() -> clienteRepository.save(cliente));
    }

    @Transactional(readOnly = true)
    public ClienteDTO obtenerPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));
        return convertirEnClienteDTO(cliente);
    }

    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }

    public List<ClienteDTO> obtenerTodos() {
        List<Cliente> clientes = clienteRepository.findAll();
        List<ClienteDTO> clienteDTOS = new ArrayList<>();

        for (Cliente cliente : clientes) {
            clienteDTOS.add(convertirEnClienteDTO(cliente));
        }
        return clienteDTOS;
    }

    @Transactional
    public ClienteDTO modificarCliente(Cliente clienteActualizado, Long id) {
        if(!Objects.equals(clienteActualizado.getClienteId(), id)) {
            throw new NoAplicaException("Los IDs de cliente no coinciden");
        }
        clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));

        return convertirEnClienteDTO(clienteRepository.save(clienteActualizado));
    }

    public ClienteDTO convertirEnClienteDTO(Cliente cliente){
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setClienteId(cliente.getClienteId());
        clienteDTO.setNombre(cliente.getNombre());
        clienteDTO.setApellido(cliente.getApellido());
        clienteDTO.setTelefono(cliente.getTelefono());
        return clienteDTO;
    }

    public void isOwner(Long idContenedor, Authentication authentication) {
        ClienteSecurity security = new ClienteSecurity(clienteRepository);

        if (!security.isOwner(idContenedor, authentication)){
            throw new AccesoNoAutorizado("No tiene permitido acceder a estos datos");
        }
    }
}
