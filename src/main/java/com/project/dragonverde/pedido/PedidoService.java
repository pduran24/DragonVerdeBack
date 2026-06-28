package com.project.dragonverde.pedido;

import com.project.dragonverde.pedido.pedidoDTO.PedidoResumenDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;

    public PedidoService(PedidoRepository pedidoRepository,
                         PedidoMapper pedidoMapper) {
        this.pedidoRepository = pedidoRepository;
        this.pedidoMapper = pedidoMapper;
    }


    public List<PedidoResumenDTO> findAll() {
        return pedidoRepository.findAll()
                .stream()
                .map(pedidoMapper::mapToResumenDTO)
                .toList();
    }

}
