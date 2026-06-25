package com.project.dragonverde.producto;

import com.project.dragonverde.config.AnalisisConfig;
import com.project.dragonverde.producto.exception.ProductoNameNotFoundException;
import com.project.dragonverde.producto.productoDTO.ProductoPrecioDTO;
import com.project.dragonverde.producto.productoDTO.ProductoResumenDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;
    private final RestClient restClient;
    private final AnalisisConfig analisisConfig;

    public ProductoService(ProductoRepository productoRepository,
                           ProductoMapper productoMapper,
                           RestClient restClient,
                           AnalisisConfig analisisConfig) {
        this.productoRepository = productoRepository;
        this.productoMapper = productoMapper;
        this.restClient = restClient;
        this.analisisConfig = analisisConfig;
    }

    public ProductoResumenDTO findByNombre(String nombre) {
        return productoRepository.findByNombre(nombre)
                .orElseThrow(() -> new ProductoNameNotFoundException(
                        "El producto no existe por ese nombre."));
    }

    public List<ProductoResumenDTO> findAll() {
        return productoRepository.findAll()
                .stream()
                .map(productoMapper::mapToResumenDTO)
                .toList();
    }

    public List<ProductoPrecioDTO> topProductosCaros() {

        return restClient.post()
                .uri(analisisConfig.baseUrl() + "/productos/analisis")
                .body(productoRepository.findAllProjectedBy())
                .retrieve()
                .body(new ParameterizedTypeReference<List<ProductoPrecioDTO>>() {});
    }
}
