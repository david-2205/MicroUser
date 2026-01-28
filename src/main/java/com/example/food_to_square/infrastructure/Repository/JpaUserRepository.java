package com.example.food_to_square.infrastructure.Repository;

import com.example.food_to_square.infrastructure.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {



}
