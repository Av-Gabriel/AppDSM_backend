package com.finanzas.backend.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginDTO(
    @NotBlank(message = "El correo no puede estar vacio")
    String correo,

    @NotBlank(message = "La contraseña no puede estar vacia")
    String contrasena
) {}