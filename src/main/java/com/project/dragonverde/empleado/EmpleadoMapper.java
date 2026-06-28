package com.project.dragonverde.empleado;

import com.project.dragonverde.empleado.empleadoDTO.EmpleadoResumenDTO;
import org.springframework.stereotype.Component;

@Component
public class EmpleadoMapper {

    public EmpleadoResumenDTO mapToEmpleadoResumenDTO(Empleado empleado) {
        return new EmpleadoResumenDTO(
                empleado.getNombre(),
                empleado.getPuesto(),
                empleado.getJefe() != null ? empleado.getJefe().getNombre() : "-",
                empleado.getSalario(),
                empleado.getFechaContratacion()
        );
    }

}
