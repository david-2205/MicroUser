package com.example.food_to_square.domain.useCase;

import com.example.food_to_square.domain.api.IPassworEncoderPort;
import com.example.food_to_square.domain.api.IRolServicePort;
import com.example.food_to_square.domain.api.IUserServicePort;
import com.example.food_to_square.domain.model.Rol;
import com.example.food_to_square.domain.model.RolUserEnum;
import com.example.food_to_square.domain.model.User;
import com.example.food_to_square.domain.spi.IUserPersistencePort;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;


public class UserUseCase implements IUserPersistencePort {

    private  final IUserServicePort userServicePort;
    private final IPassworEncoderPort passworEncoderPort;

    private final IRolServicePort rolServicePort;


    public UserUseCase( IPassworEncoderPort passworEncoderPort,IUserServicePort userServicePort,IRolServicePort rolServicePort) {
        this.userServicePort = userServicePort;
        this.rolServicePort = rolServicePort;
        this.passworEncoderPort = passworEncoderPort;
    }

    @Override
    public void saveUser(User user) {
        user.setClave(passworEncoderPort.passwordEncode(user.getClave()));
        Rol getRolUser = rolServicePort.findByName(RolUserEnum.PROPIETARIO.getValue());
        user.setRol(getRolUser);
        userServicePort.saveUser(user);
    }

    @Override
    public List<User> getAllUser() {
        return null;
    }

    @Override
    public User getUser(Long userId) {
        return null;
    }


}
