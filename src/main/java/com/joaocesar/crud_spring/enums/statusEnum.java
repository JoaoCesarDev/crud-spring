package com.joaocesar.crud_spring.enums;

public enum statusEnum {
    ATIVO("Ativo"), INATIVO("Inativo");

    private final String label;

    statusEnum(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
