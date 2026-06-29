package com.project.dragonverde.proveedor;

import com.project.dragonverde.proveedor.proveedorDTO.ProveedorResumenDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;
    private final ProveedorMapper proveedorMapper;

    public ProveedorService(ProveedorRepository proveedorRepository, ProveedorMapper proveedorMapper) {
        this.proveedorRepository = proveedorRepository;
        this.proveedorMapper = proveedorMapper;
    }

    public List<ProveedorResumenDTO> findAll() {
        return proveedorRepository.findAll()
                .stream()
                .map(proveedorMapper::mapToProveedorResumenDTO)
                .toList();
    }

}
