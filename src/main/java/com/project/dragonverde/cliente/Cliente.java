package com.project.dragonverde.cliente;


import com.project.dragonverde.pedido.Pedido;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "clientes")
@RequiredArgsConstructor
@Getter @Setter
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @Column(name = "id_cliente")
    private Integer idCliente;

    private String nombre;
    private String apodo;

    @Column(name = "id_raza")
    private Integer idRaza;

    @Column(name = "id_region")
    private Integer idRegion;

    private Integer edad;

    @Column(name = "es_miembro")
    private Integer esMiembro;

    @Column(name = "fecha_registro")
    private Date fechaRegistro;

    @Column(name = "monedas_oro")
    private BigDecimal monedasOro;

    @OneToMany(mappedBy = "cliente")
    private List<Pedido> pedidos;

}
