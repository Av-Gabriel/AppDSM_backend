package com.finanzas.backend.dto;

import java.math.BigDecimal;

import com.finanzas.backend.entity.Budget;

public record BudgetResponseDTO(
Long id,
BigDecimal montoLimite,
Integer mes,
Integer anio,
Long userId,
Long categoriaId

) {
    public BudgetResponseDTO(Budget budget){
        this(budget.getId(), budget.getMontoLimite(), budget.getMes(), budget.getAnio(), budget.getUser().getId(), budget.getCategoria().getId());
    }
} 
