package com.project.dragonverde.cliente;

import com.project.dragonverde.cliente.clienteDTO.ClienteResumenDTO;
import com.project.dragonverde.cliente.clienteDTO.ClienteRiquezaDTO;
import com.project.dragonverde.config.AnalisisConfig;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    private final RestClient restClient;
    private final AnalisisConfig analisisConfig;

    public ClienteService(ClienteRepository clienteRepository,
                          ClienteMapper clienteMapper,
                          RestClient restClient,
                          AnalisisConfig analisisConfig) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
        this.restClient = restClient;
        this.analisisConfig = analisisConfig;
    }

    public List<ClienteResumenDTO> findAll() {
       return clienteRepository.findAll()
               .stream()
               .map(clienteMapper::mapToResumenDTO)
               .toList();
    }

    public List<ClienteRiquezaDTO> topClientesRicos() {
        return restClient.post()
                .uri(analisisConfig.baseUrl() + "/clientes/analisis")
                .body(clienteRepository.findAllProjectedBy())
                .retrieve()
                .body(new ParameterizedTypeReference<List<ClienteRiquezaDTO>>() {});
    }
}
