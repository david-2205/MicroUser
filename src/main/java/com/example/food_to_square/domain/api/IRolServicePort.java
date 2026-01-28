package com.example.food_to_square.domain.api;

import com.example.food_to_square.domain.model.Rol;

public interface IRolServicePort {

    Rol findByName(String nameRol);
}
