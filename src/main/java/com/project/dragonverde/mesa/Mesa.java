package com.project.dragonverde.mesa;

import com.project.dragonverde.mesa.ubicacion.TipoUbicacion;
import com.project.dragonverde.mesa.ubicacion.TipoUbicacionConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "mesas")
@Getter @Setter
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mesa")
    private Integer idMesa;

    private Integer capacidad;

    @Convert(converter = TipoUbicacionConverter.class)
    private TipoUbicacion ubicacion;

}
