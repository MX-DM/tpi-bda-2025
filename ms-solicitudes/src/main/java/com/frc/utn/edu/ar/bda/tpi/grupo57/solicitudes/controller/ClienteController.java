package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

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
    public List<Cliente> listarClientes(){
        return clienteService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Cliente obtenerClientePorId(@PathVariable Long id){
        return clienteService.obtenerPorId(id);
    }

    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente){
        return clienteService.obtenerOCrear(cliente);
    }

    @PutMapping
    public Cliente modificarCliente(@RequestBody Cliente cliente){
        return clienteService.modificarCliente(cliente);
    }

}
