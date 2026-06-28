package com.project.dragonverde.pedido.pedidoDTO;

import com.project.dragonverde.pedido.estado.Estado;

import java.math.BigDecimal;
import java.util.Date;

public record PedidoResumenDTO(
    String nombreCliente,
    Date fechaPedido,
    Estado estado,
    BigDecimal propina
) {
}
