package com.project.dragonverde.mesa.ubicacion;

import com.project.dragonverde.mesa.ubicacion.exception.TipoUbicacionNotFoundException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class TipoUbicacionConverter implements AttributeConverter<TipoUbicacion, String> {

    @Override
    public String convertToDatabaseColumn(TipoUbicacion tipoUbicacion) {
        if (tipoUbicacion == null) {
            return null;
        }

        return switch (tipoUbicacion) {
            case JUNTO_AL_FUEGO -> "Junto al fuego";
            case SALON_PRINCIPAL ->  "Salón principal";
            case RINCON_TRANQUILO -> "Rincón tranquilo";
            case MESA_DEL_CLAN ->  "Mesa del clan";
            case TERRAZA -> "Terraza";
            case RESERVADO_PRIVADO ->   "Reservado privado";
        };
    }

    @Override
    public TipoUbicacion convertToEntityAttribute(String tipoUbicacion) {
        if (tipoUbicacion == null) {
            return null;
        }

        return switch (tipoUbicacion) {
            case "Junto al fuego" -> TipoUbicacion.JUNTO_AL_FUEGO;
            case "Salón principal" -> TipoUbicacion.SALON_PRINCIPAL;
            case "Rincón tranquilo" -> TipoUbicacion.RINCON_TRANQUILO;
            case "Mesa del clan" -> TipoUbicacion.MESA_DEL_CLAN;
            case "Terraza" -> TipoUbicacion.TERRAZA;
            case "Reservado privado" -> TipoUbicacion.RESERVADO_PRIVADO;
            default ->
                throw new TipoUbicacionNotFoundException("La ubicacion no existe:  " + tipoUbicacion);
        };
    }

}
