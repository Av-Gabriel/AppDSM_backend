package com.finanzas.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record TransactionRegistroDTO(

@NotNull(message = "El monto es obligatorio")
    @Positive(message = "El monto debe ser positivo")
    BigDecimal monto,

    @NotNull(message = "La fecha es obligatoria")
    LocalDateTime fecha,

    @Size(max = 255, message = "La descripción es demasiado larga")
    String descripcion,

    @NotNull(message = "Debes indicar una categoría")
    Long categoriaId
) {}
