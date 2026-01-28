package com.example.food_to_square.domain.useCase;

import com.example.food_to_square.domain.model.Rol;
import com.example.food_to_square.domain.model.User;
import com.example.food_to_square.domain.spi.IRolPersistencePort;
import org.springframework.stereotype.Service;

import java.util.List;


public class RolUseCase  {

    private final IRolPersistencePort rolPersistencePort;

    public RolUseCase(IRolPersistencePort rolPersistencePort) {
        this.rolPersistencePort = rolPersistencePort;
    }

    public void saveRol(Rol rol) {
    this.rolPersistencePort.saveRol(rol);
    }

    public List<Rol> getAllRol() {
        return rolPersistencePort.getAllRol();
    }

    public User getRol(Long rolId) {
        return rolPersistencePort.getRol(rolId);
    }

}
