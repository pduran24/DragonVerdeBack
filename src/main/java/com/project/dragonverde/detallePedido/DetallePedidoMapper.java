package com.project.dragonverde.detallePedido;

import com.project.dragonverde.detallePedido.detallePedidoDTO.DetallePedidoResumenDTO;
import org.springframework.stereotype.Component;

@Component
public class DetallePedidoMapper {

    public DetallePedidoResumenDTO toDetallePedidoResumenDTO(DetallePedido detallePedido){

        return new DetallePedidoResumenDTO(
                detallePedido.getPedido().getCliente().getNombre(),
                detallePedido.getProducto().getNombre(),
                detallePedido.getCantidad(),
                detallePedido.factura()
        );
    }

}
