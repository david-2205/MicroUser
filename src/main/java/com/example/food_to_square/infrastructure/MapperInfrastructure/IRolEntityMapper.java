package com.example.food_to_square.infrastructure.MapperInfrastructure;

import com.example.food_to_square.domain.model.Rol;
import com.example.food_to_square.infrastructure.Entity.RolEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface IRolEntityMapper {
    RolEntity toRolEntity(Rol rol);

    Rol toRol(RolEntity rolEntity);

}
