package com.example.food_to_square.infrastructure.Entity;

import com.example.food_to_square.domain.model.Rol;
import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "Users")
@Getter
@Setter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;

    @Column(name = "numero_documento")
    private String numeroDocumento;

    @Column(name = "celular")
    private String celular;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    private String correo;
    private String clave;

    @Column(name = "id_rol")
    private RolEntity rol;


}
