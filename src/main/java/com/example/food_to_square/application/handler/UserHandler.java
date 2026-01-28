package com.example.food_to_square.application.handler;

import com.example.food_to_square.application.dto.UserDto;
import com.example.food_to_square.application.mapper.IUserMapper;
import com.example.food_to_square.domain.useCase.UserUseCase;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserHandler {

    private final UserUseCase userUseCase;
    private final IUserMapper userMapper;


    public UserHandler(UserUseCase userUseCase, IUserMapper userMapper) {

        this.userUseCase = userUseCase;
        this.userMapper = userMapper;

    }

    public void saveUser(UserDto userDto){

        userUseCase.saveUser(userMapper.toDomain(userDto));

    }

    public List<UserDto> getAllUser()
    {

        return userUseCase.getAllUser().stream().map(userMapper::toDto).collect(Collectors.toList());

    }

    public UserDto getUser(Long userId){

        return userMapper.toDto(userUseCase.getUser(userId));

    }



}
