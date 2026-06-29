package com.project.dragonverde.categoriaProducto;

import org.springframework.stereotype.Component;

@Component
public class CategoriaProductoMapper {

    public CategoriaProductoDTO mapToCategoriaProductoDTO(CategoriaProducto categoriaProducto) {
        return new CategoriaProductoDTO(
                categoriaProducto.getTipoCategoria()
        );
    }

}
