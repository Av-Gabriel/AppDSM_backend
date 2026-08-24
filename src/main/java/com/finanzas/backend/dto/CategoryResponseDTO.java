package com.finanzas.backend.dto;

import com.finanzas.backend.entity.Category;
import com.finanzas.backend.entity.TipoCategoria;

public record CategoryResponseDTO(
    Long id,
    String nombre,
    TipoCategoria tipo,
    String icono,
    String color,
    Boolean activo,
    Long userId
) {

    public CategoryResponseDTO(Category category){
        this(category.getId(), 
        category.getNombre(), 
        category.getTipo(), 
        category.getIcono(), 
        category.getColor(),
        category.getActivo(),
        category.getUser() != null ? category.getUser().getId() : null);
    }
}
