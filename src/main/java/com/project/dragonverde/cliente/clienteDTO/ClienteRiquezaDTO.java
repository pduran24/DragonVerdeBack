package com.project.dragonverde.cliente.clienteDTO;

import java.math.BigDecimal;

public record ClienteRiquezaDTO(
        String nombre,
        BigDecimal monedasOro
) {
}
