package com.project.dragonverde.producto;

import com.project.dragonverde.producto.productoDTO.ProductoPrecioDTO;
import com.project.dragonverde.producto.productoDTO.ProductoResumenDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }


    @GetMapping
    public ResponseEntity<List<ProductoResumenDTO>> getAll() {
        return ResponseEntity.ok(productoService.findAll());
    }

    @GetMapping("/{nombre}")
    public ResponseEntity<ProductoResumenDTO> findByNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(productoService.findByNombre(nombre));
    }

    @GetMapping("/topProductosCaros")
    public ResponseEntity<List<ProductoPrecioDTO>> getTopProductosCaros() {
        return ResponseEntity.ok(productoService.topProductosCaros());
    }




}
