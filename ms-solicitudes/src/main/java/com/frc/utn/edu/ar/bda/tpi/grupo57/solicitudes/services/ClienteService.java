package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.ClienteDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Cliente;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteDTO obtenerOCrear(Cliente cliente) {
        if(cliente.getClienteId() != null) {
            return convertirEnClienteDTO(clienteRepository.findById(cliente.getClienteId())
                    .orElseGet(() -> clienteRepository.save(cliente)));
        } else {
            return convertirEnClienteDTO(clienteRepository.save(cliente));
        }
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
    public ClienteDTO modificarCliente(Cliente clienteActualizado) {
        clienteRepository.findById(clienteActualizado.getClienteId())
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
}
