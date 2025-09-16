package com.joaocesar.crud_spring.enums;

public enum Categoria {
    BACK_END("Back-End"), FRONT_END("Front-End");

    private final String value;

    Categoria(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {

        return value;
    }

    

}
