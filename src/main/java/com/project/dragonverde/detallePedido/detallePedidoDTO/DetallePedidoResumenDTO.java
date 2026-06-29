package com.project.dragonverde.detallePedido.detallePedidoDTO;

import java.math.BigDecimal;

public record DetallePedidoResumenDTO(

        String cliente,
        String producto,
        Integer cantidad,
        BigDecimal factura
) {
}
