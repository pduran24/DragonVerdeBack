package com.project.dragonverde.categoriaProducto;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/producto/categorias")
public class CategoriaProductoController {

    private final CategoriaProductoService categoriaProductoService;

    public CategoriaProductoController(CategoriaProductoService categoriaProductoService) {
        this.categoriaProductoService = categoriaProductoService;
    }


    @GetMapping
    public ResponseEntity<List<CategoriaProductoDTO>> getAll() {
        return ResponseEntity.ok(categoriaProductoService.findAll());
    }

}
