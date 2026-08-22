package com.finanzas.backend.dto;

import com.finanzas.backend.entity.TipoCategoria;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CategoryRegistroDTO(
    @NotBlank(message = "No puede estar vacio")
    @Size(min = 2, max = 100)
    String nombre,

    @NotNull(message = "El tipo es obligatorio")
    TipoCategoria tipo

) {}
