package com.project.dragonverde.raza.tipoRaza;


import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class TipoRazaConverter implements AttributeConverter<TipoRaza, String> {

    @Override
    public String convertToDatabaseColumn(TipoRaza tipoRaza) {
        if (tipoRaza == null)
            return null;

        return switch (tipoRaza) {
            case HOBBIT ->  "Hobbit";
            case ELFO ->   "Elfo";
            case ENANO ->    "Enano";
            case HUMANO ->    "Humano";
            case MAGO ->     "Mago";
            case ENT -> "Ent";
            case ORCO ->      "Orco";
            case MEDIO_ELFO ->     "Medio-elfo";
        };
    }

    @Override
    public TipoRaza convertToEntityAttribute(String valor) {
        if (valor == null)
            return null;

        return switch (valor) {
            case "Medio-elfo" -> TipoRaza.MEDIO_ELFO;
            default -> TipoRaza.valueOf(valor.toUpperCase().replace(" ", "_"));
        };
    }

}
