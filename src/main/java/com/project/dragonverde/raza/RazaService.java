package com.project.dragonverde.raza;

import com.project.dragonverde.raza.razaDTO.RazaResumenDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RazaService {

    public final RazaRepository razaRepository;
    public final RazaMapper razaMapper;

    public RazaService(RazaRepository razaRepository,
                       RazaMapper razaMapper) {
        this.razaRepository = razaRepository;
        this.razaMapper = razaMapper;
    }

    public List<RazaResumenDTO> findAll() {
        return razaRepository.findAll()
                .stream()
                .map(razaMapper::mapToRazaResumenDTO)
                .toList();
    }
}
