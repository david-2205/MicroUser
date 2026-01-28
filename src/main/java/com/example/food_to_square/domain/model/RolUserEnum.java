package com.example.food_to_square.domain.model;

public enum RolUserEnum {
    ADMINISTRADOR("administrador"),
    CLIENTE("cliente"),
    EMPLEADO("empleado"),
    PROPIETARIO("propietario");

    private final String value;

    RolUserEnum(String value) {

        this.value = value;

    }
    public String getValue() {
        return value;
    }

}
