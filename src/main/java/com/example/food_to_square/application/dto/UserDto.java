package com.example.food_to_square.application.dto;

import com.example.food_to_square.config.OlderAge;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Period;

@Getter
@Setter
public class UserDto {

    private Long id;
    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;
    private String apellido;
    @Pattern(regexp = "\\d+", message = "El documento de identidad debe ser únicamente numérico")
    private String numeroDocumento;
    @Size(max=13, message="El teléfono debe contener un máximo de 13 caracteres")
    @Pattern(regexp = "^\\+57\\d{10}$", message = "El número de celular debe iniciar con +57 y tener 10 dígitos")
    private String celular;

    @OlderAge
    @Past(message = "Debe ser mayor de edad")
    private LocalDate fechaNacimiento;

    @Email(message = "El correo debe ser válido")
    private String correo;
    private String clave;
    private Long idRol;

}
