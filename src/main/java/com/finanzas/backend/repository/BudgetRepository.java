package com.finanzas.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finanzas.backend.entity.Budget;

public interface BudgetRepository extends JpaRepository<Budget, Long> {
// traer todos los presupuestos de un usuario
List<Budget> findByUserId(Long userId);

//ver que un usuario no tenga 2 presupuestos en la misma categoria
boolean existsByUserIdAndCategoriaIdAndMesAndAnio(Long userId, Long categoriaId, Integer mes, Integer anio);

// comprueba si existe OTRO presupuesto con la misma categoria, mes y año para el usuario 
// (excluyendo el id actual en actualizaciones
boolean existsByUserIdAndCategoriaIdAndMesAndAnioAndIdNot(Long userId, Long categoriaId, Integer mes, Integer anio, Long id);
}
