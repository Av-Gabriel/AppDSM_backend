package com.finanzas.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finanzas.backend.dto.CategoryRegistroDTO;
import com.finanzas.backend.dto.CategoryResponseDTO;
import com.finanzas.backend.entity.Category;
import com.finanzas.backend.entity.TipoCategoria;
import com.finanzas.backend.service.CategoryService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // crear categoría
    @PostMapping
    public ResponseEntity<CategoryResponseDTO> crearCategoria(
            @Valid @RequestBody CategoryRegistroDTO dto,
            @RequestParam Long userId) {

        Category nuevaCategoria = categoryService.crearCategoria(dto, userId);
        CategoryResponseDTO respuesta = new CategoryResponseDTO(nuevaCategoria);

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    // obtener categorías de un usuario (fijas + propias)
    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> obtenerCategorias(@RequestParam Long userId) {
        List<Category> categorias = categoryService.obtenerCategoriasUsuario(userId);
        List<CategoryResponseDTO> dtos = categorias.stream()
        .map(CategoryResponseDTO::new)
        .toList();
        
        return ResponseEntity.ok(dtos);
    }

    // obtener categorías filtradas por tipo (gasto/ingreso)
    @GetMapping("/filtrar")
    public ResponseEntity<List<CategoryResponseDTO>> obtenerCategoriasPorTipo(
            @RequestParam TipoCategoria tipo,
            @RequestParam Long userId) {

        List<Category> categorias = categoryService.obtenerCategoriasPorTipo(tipo, userId);
        List<CategoryResponseDTO> dtos = categorias.stream().map(CategoryResponseDTO::new).toList();
        return ResponseEntity.ok(dtos);
    }

    // actualizar categoría
    @PutMapping
    public ResponseEntity<CategoryResponseDTO> actualizarCategoria(
            @Valid @RequestBody CategoryRegistroDTO dto,
            @RequestParam Long categoriaId,
            @RequestParam Long userId) {

        Category categoria = categoryService.actualizarCategoria(categoriaId, dto, userId);
        CategoryResponseDTO respuesta = new CategoryResponseDTO(categoria);

        return ResponseEntity.ok(respuesta);
    }

    // eliminar categoría
    @DeleteMapping
    public ResponseEntity<Void> eliminarCategoria(
            @RequestParam Long categoriaId,
            @RequestParam Long userId) {

        categoryService.eliminarCategoria(categoriaId, userId);

        return ResponseEntity.noContent().build();
    }
}