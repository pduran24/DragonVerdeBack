package com.project.dragonverde.categoriaProducto;

import com.project.dragonverde.categoriaProducto.tipoCategoriaProducto.TipoCategoria;
import com.project.dragonverde.categoriaProducto.tipoCategoriaProducto.TipoCategoriaConverter;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "categorias_producto")
@Getter @Setter
public class CategoriaProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @Column(name = "id_categoria")
    private Long idCategoria;

    @Convert(converter = TipoCategoriaConverter.class)
    private TipoCategoria tipoCategoria;
}
