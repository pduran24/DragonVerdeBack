package com.project.dragonverde.raza;

import com.project.dragonverde.raza.razaDTO.RazaResumenDTO;
import org.springframework.stereotype.Component;

@Component
public class RazaMapper {

    public RazaResumenDTO mapToRazaResumenDTO(Raza raza) {
        return new RazaResumenDTO(
                raza.getTipoRaza(),
                raza.getEsperanzaVida(),
                raza.getDescripcion()
        );
    }

}
