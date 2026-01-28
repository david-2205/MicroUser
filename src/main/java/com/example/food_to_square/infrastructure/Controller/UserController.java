package com.example.food_to_square.infrastructure.Controller;

import com.example.food_to_square.application.dto.UserDto;
import com.example.food_to_square.application.handler.UserHandler;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/users")
@AllArgsConstructor

public class UserController {

    private final UserHandler userHandler;


    //Crear usuario
    @PostMapping("/save")
    @PreAuthorize("hasRole('propietario')")
    public ResponseEntity<UserResponse> saveUser(@Valid @RequestBody UserDto userDto){
        UserResponse userResponse = userHandler.saveUser(userDto);
        return ResponseEntity.ok(userResponse);
    }

    //Listar Usuarios
    @GetMapping
    public List<UserDto> getAllUserDtos(){
        return userHandler.getAllUser();
    }

    //Mostrar usuario por el identificador
    @GetMapping("/{userId}")
    public UserDto getUser(@PathVariable Long userId){
        return userHandler.getUser(userId);
    }

}
