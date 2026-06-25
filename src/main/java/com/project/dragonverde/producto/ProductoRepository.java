package com.project.dragonverde.producto;

import com.project.dragonverde.producto.productoDTO.ProductoPrecioDTO;
import com.project.dragonverde.producto.productoDTO.ProductoResumenDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    Optional<ProductoResumenDTO> findByNombre(String nombre);
    List<ProductoPrecioDTO> findAllProjectedBy();
}
