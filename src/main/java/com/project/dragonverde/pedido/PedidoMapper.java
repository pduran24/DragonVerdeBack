package com.project.dragonverde.pedido;

import com.project.dragonverde.pedido.pedidoDTO.PedidoResumenDTO;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public PedidoResumenDTO mapToResumenDTO(Pedido pedido) {
        return new PedidoResumenDTO(
                pedido.getCliente().getNombre(),
                pedido.getFechaPedido(),
                pedido.getEstado(),
                pedido.getPropina()
        );
    }

}
