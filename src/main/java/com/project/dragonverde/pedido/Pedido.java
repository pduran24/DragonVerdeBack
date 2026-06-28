package com.project.dragonverde.pedido;

import com.project.dragonverde.cliente.Cliente;
import com.project.dragonverde.pedido.estado.Estado;
import com.project.dragonverde.pedido.estado.EstadoConverter;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "pedidos")
@Getter @Setter
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    @Setter(AccessLevel.NONE)
    private int idPedido;

    @Column(name = "id_empleado")
    @Setter(AccessLevel.NONE)
    private int idEmpleado;

    @Column(name = "id_mesa")
    @Setter(AccessLevel.NONE)
    private int idMesa;

    @Column(name = "fecha_pedido")
    @Setter(AccessLevel.NONE)
    private Date fechaPedido;

    @Convert(converter = EstadoConverter.class)
    private Estado estado;

    private BigDecimal propina;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

}