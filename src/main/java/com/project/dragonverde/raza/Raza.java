package com.project.dragonverde.raza;


import com.project.dragonverde.raza.tipoRaza.TipoRaza;
import com.project.dragonverde.raza.tipoRaza.TipoRazaConverter;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "razas")
@Getter @Setter
public class Raza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Integer idRaza;

    @Convert(converter = TipoRazaConverter.class)
    @Column(name = "nombre")
    private TipoRaza tipoRaza;

    @Column(name = "esperanza_vida")
    private Integer esperanzaVida;

    @Max(300)
    private String descripcion;
}
