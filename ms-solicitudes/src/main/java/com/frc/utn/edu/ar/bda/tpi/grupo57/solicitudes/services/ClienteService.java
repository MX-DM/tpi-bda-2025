package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Cliente;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente obtenerOCrear(Cliente cliente) {
        return clienteRepository.findById(cliente.getClienteId())
                .orElseGet(() -> clienteRepository.save(cliente));
    }

    @Transactional(readOnly = true)
    public Cliente obtenerPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));
    }

    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }

    public List<Cliente> obtenerTodos() {
        return clienteRepository.findAll();
    }

    public Cliente modificarCliente(Cliente clienteActualizado) {
        clienteRepository.findById(clienteActualizado.getClienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));

        return clienteRepository.save(clienteActualizado);
    }
}
