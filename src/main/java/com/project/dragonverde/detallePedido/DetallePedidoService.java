package com.project.dragonverde.detallePedido;

import com.project.dragonverde.detallePedido.detallePedidoDTO.DetallePedidoResumenDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;
    private final DetallePedidoMapper detallePedidoMapper;

    public DetallePedidoService(DetallePedidoRepository detallePedidoRepository, DetallePedidoMapper detallePedidoMapper) {
        this.detallePedidoRepository = detallePedidoRepository;
        this.detallePedidoMapper = detallePedidoMapper;
    }


    public List<DetallePedidoResumenDTO> findAll() {
        return detallePedidoRepository.findAll()
                .stream()
                .map(detallePedidoMapper::toDetallePedidoResumenDTO)
                .toList();
    }

}
