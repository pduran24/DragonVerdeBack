package com.project.dragonverde.empleado.puesto;

import com.project.dragonverde.empleado.puesto.exception.PuestounkownException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class PuestoConverter implements AttributeConverter<Puesto, String> {

    @Override
    public String convertToDatabaseColumn(Puesto puesto) {
        if (puesto == null)
            return null;

        return switch (puesto) {
            case GERENTE ->  "Gerente";
            case JEFE_DE_SALA ->  "Jefe de Sala";
            case COCINERO_JEFE ->   "Cocinero Jefe";
            case BARDO ->     "Bardo";
            case CAMARERO ->     "Camarero";
            case COCINERO ->     "Cocinero";
            case AYUDANTE_DE_COCINA ->    "Ayudante de Cocina";
            case MOZO ->      "Mozo";
        };
    }

    @Override
    public Puesto convertToEntityAttribute(String valor) {
        if (valor == null)
            return null;

        return switch (valor) {
            case "Gerente" -> Puesto.GERENTE;
            case "Jefe de Sala", "Jefa de Sala" -> Puesto.JEFE_DE_SALA;
            case "Cocinero Jefe", "Cocinera Jefa" -> Puesto.COCINERO_JEFE;
            case "Bardo" -> Puesto.BARDO;
            case "Camarero", "Camarera" -> Puesto.CAMARERO;
            case "Cocinero", "Cocinera Jefe" -> Puesto.COCINERO;
            case "Ayudante de Cocina" -> Puesto.AYUDANTE_DE_COCINA;
            case "Mozo" -> Puesto.MOZO;

            default ->
                throw new PuestounkownException("Puesto desconocido: " + valor);
        };
    }

}
