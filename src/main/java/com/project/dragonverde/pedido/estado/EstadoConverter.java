package com.project.dragonverde.pedido.estado;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class EstadoConverter implements AttributeConverter<Estado, String> {

    @Override
    public String convertToDatabaseColumn(Estado estado) {
        if (estado == null)
            return null;

        return estado.name().toLowerCase();
    }

    @Override
    public Estado convertToEntityAttribute(String nombre) {
        if (nombre == null)
            return null;

        return Estado.valueOf(nombre.toUpperCase());
    }
}