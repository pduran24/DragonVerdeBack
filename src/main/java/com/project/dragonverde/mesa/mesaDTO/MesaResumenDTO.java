package com.project.dragonverde.mesa.mesaDTO;

import com.project.dragonverde.mesa.ubicacion.TipoUbicacion;

public record MesaResumenDTO(
        Integer capacidad,
        TipoUbicacion ubicacion
) {
}
