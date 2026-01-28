package com.example.food_to_square.domain.spi;

import com.example.food_to_square.domain.model.User;

import java.util.List;

public interface IUserPersistencePort {

    void saveUser(User user);
    List<User> getAllUser();
    User getUser(Long userId);

}
