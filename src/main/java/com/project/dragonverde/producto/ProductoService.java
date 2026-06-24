package com.project.dragonverde.producto;

import com.project.dragonverde.config.AnalisisConfig;
import com.project.dragonverde.producto.productoDTO.ProductoPrecioDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final RestClient restClient;
    private final AnalisisConfig analisisConfig;

    public ProductoService(ProductoRepository productoRepository, RestClient restClient,  AnalisisConfig analisisConfig) {
        this.productoRepository = productoRepository;
        this.restClient = restClient;
        this.analisisConfig = analisisConfig;
    }

    public Producto findByNombre(String nombre) {
        return productoRepository.findByNombre(nombre);
    }

    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    public List<ProductoPrecioDTO> topProductosCaros() {

        return restClient.post()
                .uri(analisisConfig.baseUrl() + "/productos/analisis")
                .body(productoRepository.findAllProjectedBy())
                .retrieve()
                .body(new ParameterizedTypeReference<List<ProductoPrecioDTO>>() {});
    }
}
