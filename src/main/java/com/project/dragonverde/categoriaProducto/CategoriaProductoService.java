package com.project.dragonverde.categoriaProducto;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaProductoService {

    private final CategoriaProductoRepository categoriaProductoRepository;
    private final CategoriaProductoMapper categoriaProductoMapper;

    public CategoriaProductoService(CategoriaProductoRepository categoriaProductoRepository,
                                    CategoriaProductoMapper categoriaProductoMapper) {
        this.categoriaProductoRepository = categoriaProductoRepository;
        this.categoriaProductoMapper = categoriaProductoMapper;
    }

    public List<CategoriaProductoDTO> findAll() {
        return categoriaProductoRepository.findAll()
                .stream()
                .map(categoriaProductoMapper::mapToCategoriaProductoDTO)
                .toList();
    }

}
