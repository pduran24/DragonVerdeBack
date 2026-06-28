package com.project.dragonverde.raza.razaDTO;

import com.project.dragonverde.raza.tipoRaza.TipoRaza;

public record RazaResumenDTO(

        TipoRaza tipoRaza,
        Integer esperanzaVida,
        String descripcion
) {
}
