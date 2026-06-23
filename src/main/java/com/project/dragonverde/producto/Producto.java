package com.project.dragonverde.producto;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "productos")
@Getter @Setter
@RequiredArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Integer id_producto;

    private String nombre;
    private Integer id_categoria;
    private Integer id_proveedor;
    private BigDecimal precio;
    private Integer stock;
    private Integer es_alcoholico;
    private Double graduacion;
}
