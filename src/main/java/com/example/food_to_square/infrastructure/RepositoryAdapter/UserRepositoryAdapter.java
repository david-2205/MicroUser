package com.example.food_to_square.infrastructure.RepositoryAdapter;

import com.example.food_to_square.domain.api.IUserServicePort;
import com.example.food_to_square.domain.model.User;
import com.example.food_to_square.infrastructure.MapperInfrastructure.IUserEntityMapper;
import com.example.food_to_square.infrastructure.Repository.JpaUserRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRepositoryAdapter implements IUserServicePort {

    private final JpaUserRepository jpaUserRepository;
    private final IUserEntityMapper userEntityMapper;


    public UserRepositoryAdapter(JpaUserRepository jpaUserRepository, IUserEntityMapper userEntityMapper) {
        this.jpaUserRepository = jpaUserRepository;
        this.userEntityMapper = userEntityMapper;
    }

    @Override
    public void saveUser(User user) {

        jpaUserRepository.save(userEntityMapper.toEntityUser(user));

    }

}
