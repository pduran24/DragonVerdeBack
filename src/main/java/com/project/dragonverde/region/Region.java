package com.project.dragonverde.region;


import com.project.dragonverde.region.territorio.TipoTerritorio;
import com.project.dragonverde.region.territorio.TipoTerritorioConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "regiones")
@Getter @Setter
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_region")
    private Integer idRegion;

    private String nombre;

    @Convert(converter = TipoTerritorioConverter.class)
    private TipoTerritorio territorio;

    private String clima;

}