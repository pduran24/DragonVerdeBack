package com.project.dragonverde.proveedor;

import com.project.dragonverde.proveedor.proveedorDTO.ProveedorResumenDTO;
import org.springframework.stereotype.Component;

@Component
public class ProveedorMapper {

    public ProveedorResumenDTO mapToProveedorResumenDTO(Proveedor proveedor){
        return new ProveedorResumenDTO(
                proveedor.getNombre(),
                proveedor.getRegion().getNombre(),
                proveedor.getContacto()
        );
    }
}
