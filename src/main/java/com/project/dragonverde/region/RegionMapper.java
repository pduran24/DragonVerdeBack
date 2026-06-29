package com.project.dragonverde.region;

import com.project.dragonverde.region.regionDTO.RegionResumenDTO;
import org.springframework.stereotype.Component;

@Component
public class RegionMapper {

    public RegionResumenDTO toRegionResumenDTO(Region region){
        return new RegionResumenDTO(
                region.getNombre(),
                region.getTerritorio(),
                region.getClima()
        );
    }
}
