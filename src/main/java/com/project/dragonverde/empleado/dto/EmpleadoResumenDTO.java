package com.project.dragonverde.empleado.dto;

import com.project.dragonverde.empleado.puesto.Puesto;

import java.math.BigDecimal;
import java.util.Date;

public record EmpleadoResumenDTO(
        String nombre,
        Puesto puesto,
        String jefe,
        BigDecimal salario,
        Date fechaContratacion
) {
}
