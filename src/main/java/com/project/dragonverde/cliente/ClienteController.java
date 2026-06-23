package com.project.dragonverde.cliente;


import com.project.dragonverde.cliente.clienteDTO.ClienteResumenDTO;
import com.project.dragonverde.cliente.clienteDTO.ClienteRiquezaDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<List<ClienteResumenDTO>> getAll() {
        return ResponseEntity.ok(clienteService.findAll());
    }

    @GetMapping("/topClientesRicos")
    public ResponseEntity<List<ClienteRiquezaDTO>> getTopClientesRicos() {
        return ResponseEntity.ok(clienteService.topClientesRicos());
    }
}
