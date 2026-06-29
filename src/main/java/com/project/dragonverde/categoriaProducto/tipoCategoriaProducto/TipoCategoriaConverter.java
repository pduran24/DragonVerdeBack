package com.project.dragonverde.categoriaProducto.tipoCategoriaProducto;

import com.project.dragonverde.categoriaProducto.tipoCategoriaProducto.exception.TipoCategoriaNotExitsException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class TipoCategoriaConverter implements AttributeConverter<TipoCategoria, String> {

    @Override
    public String convertToDatabaseColumn(TipoCategoria tipoCategoria) {
        if (tipoCategoria == null) {
            return null;
        }

        return switch (tipoCategoria) {
            case BEBIDAS_ALCOHOLICAS -> "Bebidas Alcohólicas";
            case BEBIDAS_SIN_ALCOHOL -> "Bebidas Sin Alcohol";
            case COMIDAS ->  "Comidas";
            case TABACO_DE_PIPA -> "Tabaco de Pipa";
            case ESPECIALES ->  "Especiales";
        };
    }

    @Override
    public TipoCategoria convertToEntityAttribute(String tipoCategoria) {
        if (tipoCategoria == null) {
            return null;
        }

        return switch (tipoCategoria) {
            case "Bebidas Alcoholicas" -> TipoCategoria.BEBIDAS_ALCOHOLICAS;
            case "Bebidas Sin Alcohol" -> TipoCategoria.BEBIDAS_SIN_ALCOHOL ;
            case "Comidas" -> TipoCategoria.COMIDAS;
            case "Tabaco de Pipa" -> TipoCategoria.TABACO_DE_PIPA;
            case "Especiales" -> TipoCategoria.ESPECIALES;

            default ->
                throw new TipoCategoriaNotExitsException("La categoria no existe: " + tipoCategoria);
        };
    }
}
