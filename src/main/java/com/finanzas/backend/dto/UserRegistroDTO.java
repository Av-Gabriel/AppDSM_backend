package com.finanzas.backend.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRegistroDTO(
    @NotBlank(message = "No puede estar vacio")
    @Size(min = 2, max = 100)
    String nombre,

    @NotBlank(message = "El apellido no puede estar vacio")
    @Size(min = 2, max = 100)
    String apellido,

    @NotBlank(message = "El nombre de usuario no puede estar vacio")
    @Size(min = 2, max = 50)
    String nombreUsuario,

    @NotBlank(message = "El email no puede estar vacio")
    @Email(message = "El email debe tener un formato correcto")
    String correo,

    @NotBlank(message = "La contraseña no puede estar vacio")
    @Size(min = 4, max = 30)
    String contrasena,
    
    LocalDate fechaNacimiento
    
) {

}

