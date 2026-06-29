package com.project.dragonverde.proveedor;

import com.project.dragonverde.region.Region;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "proveedores")
@Getter @Setter
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proveedor")
    @Setter(AccessLevel.NONE)
    private Integer idProveedor;

    private String nombre;

    @ManyToOne
    @JoinColumn(name = "id_region")
    private Region region;

    private String contacto;
}