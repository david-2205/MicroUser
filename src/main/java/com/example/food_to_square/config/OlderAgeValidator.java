package com.example.food_to_square.config;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.time.Period;

public class OlderAgeValidator implements ConstraintValidator<OlderAge, LocalDate> {

    @Override
    public boolean isValid(LocalDate fechaNacimiento, ConstraintValidatorContext context) {

        int edad = Period
                .between(fechaNacimiento, LocalDate.now())
                .getYears();

        return edad >= 18;

    }
}
