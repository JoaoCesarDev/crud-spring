package com.joaocesar.crud_spring.enums.conversores;

import java.util.stream.Stream;

import com.joaocesar.crud_spring.enums.Categoria;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;


@Converter(autoApply = true)
public class CategoriaConversor implements AttributeConverter<Categoria, String>{

    @Override
    public String convertToDatabaseColumn(Categoria attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getValue();
    }

    @Override
    public Categoria convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return null;
        }
        return Stream.of(Categoria.values())
                .filter(categoria -> categoria.getValue().equalsIgnoreCase(dbData))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada: " + dbData));
    }

}
