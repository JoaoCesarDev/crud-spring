package com.joaocesar.crud_spring.enums.conversores;

import java.util.stream.Stream;

import com.joaocesar.crud_spring.enums.statusEnum;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class statusConversor implements AttributeConverter<statusEnum, String> {

    @Override
    public String convertToDatabaseColumn(statusEnum attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getLabel();
    }

    @Override
    public statusEnum convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return Stream.of(statusEnum.values())
                .filter(status -> status.getLabel().equalsIgnoreCase(dbData))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Status não encontrado: " + dbData));
    }
}
