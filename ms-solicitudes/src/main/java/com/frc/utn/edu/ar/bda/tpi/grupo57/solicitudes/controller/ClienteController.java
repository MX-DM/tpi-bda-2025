package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.ClienteDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Cliente;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.ClienteService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<ClienteDTO> listarClientes(){
        return clienteService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ClienteDTO obtenerClientePorId(@PathVariable Long id){
        return clienteService.obtenerPorId(id);
    }

    @PostMapping
    public ClienteDTO crearCliente(@RequestBody Cliente cliente){
        return clienteService.convertirEnClienteDTO(clienteService.obtenerOCrear(cliente));
    }

    @PutMapping
    public ClienteDTO modificarCliente(@RequestBody Cliente cliente){
        return clienteService.modificarCliente(cliente);
    }

}
