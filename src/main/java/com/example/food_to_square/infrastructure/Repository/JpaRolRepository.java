package com.example.food_to_square.infrastructure.Repository;

import com.example.food_to_square.infrastructure.Entity.RolEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaRolRepository extends JpaRepository <RolEntity, Long> {

    RolEntity findByName(String rolName);

}
