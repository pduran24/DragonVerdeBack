package com.project.dragonverde.producto.productoDTO;

import java.math.BigDecimal;

public record ProductoPrecioDTO(
        String nombre,
        BigDecimal precio
) {
}
