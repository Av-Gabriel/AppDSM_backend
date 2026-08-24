package com.finanzas.backend.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BudgetRegistroDTO(
@NotNull(message = "El monto límite es obligatorio")
@Positive(message = "El monto límite debe ser positivo")
BigDecimal montoLimite,

@NotNull(message = "El mes es obligatorio")
Integer mes,

@NotNull(message = "El año es obligatorio")
Integer anio,

 @NotNull(message = "Debés indicar una categoría")
Long categoriaId
) {
    
}
