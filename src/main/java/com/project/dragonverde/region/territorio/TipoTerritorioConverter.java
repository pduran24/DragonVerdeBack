package com.project.dragonverde.region.territorio;

import com.project.dragonverde.region.territorio.exception.TipoTerritorioNotExitsException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class TipoTerritorioConverter implements AttributeConverter<TipoTerritorio, String> {

    @Override
    public String convertToDatabaseColumn(TipoTerritorio tipoTerritorio) {
        if (tipoTerritorio == null) {
            return null;
        }

        return switch (tipoTerritorio) {
            case PUEBLO_LIBRE ->  "Pueblo Libre";
            case TERRITORIO_SALVAJE ->   "Territorio Salvaje";
            case REINO ->      "Reino";
            case TIERRA_HOSTIL ->    "Tierra Hostil";
        };
    }

    @Override
    public TipoTerritorio convertToEntityAttribute(String tipoTerritorio) {
        if (tipoTerritorio == null) {
            return null;
        }

        return switch (tipoTerritorio) {
            case "Pueblo Libre" -> TipoTerritorio.PUEBLO_LIBRE;
            case "Territorio Salvaje" -> TipoTerritorio.TERRITORIO_SALVAJE;
            case "Reino" -> TipoTerritorio.REINO;
            case "Tierra Hostil" -> TipoTerritorio.TIERRA_HOSTIL;

            default ->
                throw new TipoTerritorioNotExitsException("El tipo de territorio no existe: " + tipoTerritorio);
        };
    }
}