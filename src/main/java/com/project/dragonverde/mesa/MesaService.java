package com.project.dragonverde.mesa;

import com.project.dragonverde.mesa.mesaDTO.MesaResumenDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesaService {

    private final MesaRepository mesaRepository;
    private final MesaMapper mesaMapper;

    public MesaService(MesaRepository mesaRepository,
                       MesaMapper mesaMapper) {
        this.mesaRepository = mesaRepository;
        this.mesaMapper = mesaMapper;
    }

    public List<MesaResumenDTO> findAll(){
        return mesaRepository.findAll()
                .stream()
                .map(mesaMapper::mapToMesaResumenDTO)
                .toList();
    }
}