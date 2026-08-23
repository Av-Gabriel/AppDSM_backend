package com.finanzas.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import com.finanzas.backend.entity.Category;
import com.finanzas.backend.entity.TipoCategoria;

public interface CategoryRepository extends JpaRepository<com.finanzas.backend.entity.Category, Long>{


// Trae las categorías que un usuario puede usar:
// las fijas del sistema (user = null) + las propias de ese usuario (user.id = userId)
List<Category> findByUserIsNullOrUserId(Long userId);

// Valida si ya existe una categoría FIJA con ese nombre (sin dueño)
boolean existsByNombreAndUserIsNull(String nombre);

// Valida si ya existe una categoría con ese nombre creada por ESE usuario en particular
boolean existsByNombreAndUserId(String nombre, Long userId);

//consulta para filtrar entre categorias de gastos e ingresos de un usuario
@Query("SELECT c FROM Category c WHERE c.tipo = :tipo AND (c.user IS NULL OR c.user.id = :userId)")
List<Category> findByTipoParaUsuario(@Param("tipo") TipoCategoria tipo, @Param("userId") Long userId);

}



