package com.project.dragonverde.cliente;

import com.project.dragonverde.cliente.clienteDTO.ClienteResumenDTO;
import com.project.dragonverde.cliente.clienteDTO.ClienteRiquezaDTO;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteResumenDTO mapToResumenDTO(Cliente cliente) {
        return new ClienteResumenDTO(
                cliente.getNombre(),
                cliente.getApodo(),
                cliente.getEdad()
        );
    }

}
