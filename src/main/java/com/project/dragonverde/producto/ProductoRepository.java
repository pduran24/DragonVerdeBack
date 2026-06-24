package com.project.dragonverde.producto;

import com.project.dragonverde.producto.productoDTO.ProductoPrecioDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    Producto findByNombre(String nombre);
    List<ProductoPrecioDTO> findAllProjectedBy();
}
