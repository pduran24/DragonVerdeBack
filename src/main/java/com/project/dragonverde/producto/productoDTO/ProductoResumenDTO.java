package com.project.dragonverde.producto.productoDTO;

import java.math.BigDecimal;

public record ProductoResumenDTO(
        String nombre,
        BigDecimal precio,
        Integer stock
) {
}
