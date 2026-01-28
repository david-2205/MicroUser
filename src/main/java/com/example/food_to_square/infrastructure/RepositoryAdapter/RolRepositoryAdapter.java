package com.example.food_to_square.infrastructure.RepositoryAdapter;

import com.example.food_to_square.domain.api.IRolServicePort;
import com.example.food_to_square.domain.model.Rol;
import com.example.food_to_square.infrastructure.Entity.RolEntity;
import com.example.food_to_square.infrastructure.MapperInfrastructure.IRolEntityMapper;
import com.example.food_to_square.infrastructure.Repository.JpaRolRepository;
import org.springframework.stereotype.Component;

@Component
public class RolRepositoryAdapter implements IRolServicePort {

    private final IRolEntityMapper rolEntityMapper;
    private final JpaRolRepository jpaRolRepository;


    public RolRepositoryAdapter(IRolEntityMapper rolEntityMapper,JpaRolRepository jpaRolRepository) {
        this.rolEntityMapper = rolEntityMapper;
        this.jpaRolRepository = jpaRolRepository;
    }

    @Override
    public Rol findByName(String nameRol) {
        RolEntity rolEntity = jpaRolRepository.findByName(nameRol);
        return rolEntityMapper.toRol(rolEntity);
    }
}
