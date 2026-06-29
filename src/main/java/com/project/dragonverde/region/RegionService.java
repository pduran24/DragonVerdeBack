package com.project.dragonverde.region;

import com.project.dragonverde.region.regionDTO.RegionResumenDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegionService {

    private final RegionRepository regionRepository;
    private final RegionMapper regionMapper;

    public RegionService(RegionRepository regionRepository,
                         RegionMapper regionMapper) {
        this.regionRepository = regionRepository;
        this.regionMapper = regionMapper;
    }

    public List<RegionResumenDTO> findAll() {
        return regionRepository.findAll()
                .stream()
                .map(regionMapper::toRegionResumenDTO)
                .toList();
    }

}