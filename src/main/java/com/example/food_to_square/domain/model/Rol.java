package com.example.food_to_square.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder

public class Rol {

    private int id;
    private String nombre;
    private String descripcion;

}
