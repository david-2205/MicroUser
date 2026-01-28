package com.example.food_to_square.application.mapper;

import com.example.food_to_square.application.dto.RolDto;
import com.example.food_to_square.domain.model.Rol;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface IRolMapper {

    RolDto toRolDto(Rol rol);

}
