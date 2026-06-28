package com.project.dragonverde.empleado;


import com.project.dragonverde.empleado.puesto.Puesto;
import com.project.dragonverde.empleado.puesto.PuestoConverter;
import com.project.dragonverde.raza.Raza;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "empleados")
@Getter @Setter
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @Column(name = "id_empleado")
    private int idEmpleado;

    private String nombre;

    @Convert(converter = PuestoConverter.class)
    private Puesto puesto;

    @ManyToOne
    @JoinColumn(name = "id_jefe")
    private Empleado jefe;

    private BigDecimal salario;

    @Setter(AccessLevel.NONE)
    @Column(name = "fecha_contratacion")
    private Date fechaContratacion;

    @ManyToOne
    @JoinColumn(name = "id_raza")
    private Raza raza;
}
