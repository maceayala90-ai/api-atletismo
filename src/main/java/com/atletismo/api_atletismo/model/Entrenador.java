package com.atletismo.api_atletismo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "entrenadores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 80)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Column(nullable = false, length = 80)
    private String apellido;

    @NotBlank(message = "El DNI es obligatorio")
    @Column(nullable = false, unique = true, length = 20)
    private String dni;

    @Email(message = "El formato del correo no es válido")
    @Column(length = 100)
    private String email;

    @Column(length = 80)
    private String especialidad;
}