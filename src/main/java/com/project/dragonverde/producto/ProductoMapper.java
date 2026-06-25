package com.project.dragonverde.producto;

import com.project.dragonverde.producto.productoDTO.ProductoResumenDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public ProductoResumenDTO mapToResumenDTO(Producto producto) {
        return new ProductoResumenDTO(
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock()
        );
    }

}
