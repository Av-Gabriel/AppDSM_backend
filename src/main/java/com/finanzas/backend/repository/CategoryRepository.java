package com.finanzas.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

import com.finanzas.backend.entity.Category;
import com.finanzas.backend.entity.TipoCategoria;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query("SELECT c FROM Category c WHERE c.id = :id AND c.activo = true AND (c.user IS NULL OR c.user.id = :userId)")
    Optional<Category> findByIdAndUserIsNullOrUserId(@Param("id") Long id, @Param("userId") Long userId);

    Optional<Category> findByIdAndUserId(Long id, Long userId);

    boolean existsByNombreAndUserIdAndIdNot(String nombre, Long userId, Long id);

    @Query("SELECT c FROM Category c WHERE c.activo = true AND (c.user IS NULL OR c.user.id = :userId)")
    List<Category> findByUserIsNullOrUserId(@Param("userId") Long userId);

    boolean existsByNombreAndUserIsNull(String nombre);

    boolean existsByNombreAndUserId(String nombre, Long userId);

    @Query("SELECT c FROM Category c WHERE c.activo = true AND c.tipo = :tipo AND (c.user IS NULL OR c.user.id = :userId)")
    List<Category> findByTipoParaUsuario(@Param("tipo") TipoCategoria tipo, @Param("userId") Long userId);
}