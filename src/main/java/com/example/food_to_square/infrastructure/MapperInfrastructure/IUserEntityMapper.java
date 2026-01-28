package com.example.food_to_square.infrastructure.MapperInfrastructure;

import com.example.food_to_square.domain.model.User;
import com.example.food_to_square.infrastructure.Entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        uses = {IRolEntityMapper.class}
)
public interface IUserEntityMapper {

    User toDomain(UserEntity userEntity);
    UserEntity toEntityUser(User user);

}
