package com.project.dragonverde.empleado;

import com.project.dragonverde.empleado.empleadoDTO.EmpleadoResumenDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService {

    private final  EmpleadoRepository empleadoRepository;
    private final EmpleadoMapper empleadoMapper;

    public EmpleadoService(EmpleadoRepository empleadoRepository,
                           EmpleadoMapper empleadoMapper) {
        this.empleadoRepository = empleadoRepository;
        this.empleadoMapper = empleadoMapper;
    }

    public List<EmpleadoResumenDTO> findAll() {
        return empleadoRepository.findAll()
                .stream()
                .map(empleadoMapper::mapToEmpleadoResumenDTO)
                .toList();
    }

}
