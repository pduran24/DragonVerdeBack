package com.project.dragonverde.region.regionDTO;

import com.project.dragonverde.region.territorio.TipoTerritorio;

public record RegionResumenDTO(
        String nombre,
        TipoTerritorio territorio,
        String clima
) {
}
