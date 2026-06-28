package com.project.dragonverde.mesa;

import com.project.dragonverde.mesa.mesaDTO.MesaResumenDTO;
import org.springframework.stereotype.Component;

@Component
public class MesaMapper {

    public MesaResumenDTO mapToMesaResumenDTO(Mesa mesa) {

        return new MesaResumenDTO(
                mesa.getCapacidad(),
                mesa.getUbicacion()
        );
    }
}