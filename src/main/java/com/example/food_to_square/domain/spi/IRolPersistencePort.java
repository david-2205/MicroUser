package com.example.food_to_square.domain.spi;

import com.example.food_to_square.domain.model.Rol;
import com.example.food_to_square.domain.model.User;

import java.util.List;

public interface IRolPersistencePort {

    void saveRol(Rol rol);
    List<Rol> getAllRol();
    User getRol(Long rolId);

}
