package com.project.dragonverde.producto;

import java.math.BigDecimal;

public record ProductoDTO(
        String nombre,
        BigDecimal precio
) {
}
