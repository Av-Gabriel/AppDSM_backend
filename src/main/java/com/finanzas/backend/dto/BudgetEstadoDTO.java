package com.finanzas.backend.dto;

import java.math.BigDecimal;

public record BudgetEstadoDTO(
    Long budgetId,
    String categoriaNombre,
    BigDecimal asignado,
    BigDecimal gastado,
    BigDecimal disponible) {}
