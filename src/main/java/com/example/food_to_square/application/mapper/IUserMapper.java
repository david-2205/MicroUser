package com.example.food_to_square.application.mapper;

import com.example.food_to_square.application.dto.UserDto;
import com.example.food_to_square.domain.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring",
unmappedSourcePolicy = ReportingPolicy.IGNORE,
unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface IUserMapper {

    IRolMapper INSTANCE = Mappers.getMapper(IRolMapper.class);
    User toDomain(UserDto userDto);
    UserDto toDto(User user);

}
