package com.finanzas.backend.service;


import java.util.List;
import org.springframework.stereotype.Service;

import com.finanzas.backend.dto.CategoryRegistroDTO;
import com.finanzas.backend.entity.Category;
import com.finanzas.backend.entity.TipoCategoria;
import com.finanzas.backend.entity.User;
import com.finanzas.backend.repository.CategoryRepository;
import com.finanzas.backend.repository.UserRepository;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public CategoryService(CategoryRepository categoryRepository, UserRepository userRepository){
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;

    }
    //mostrar las categorias de un usuario
        public List<Category> obtenerCategoriasUsuario (Long userId){
        return categoryRepository.findByUserIsNullOrUserId(userId);
    }
        // filtra las categorias por gasto o ingreso (para filtro)
        public List<Category> obtenerCategoriasPorTipo(TipoCategoria tipo, Long userId){
            return categoryRepository.findByTipoParaUsuario(tipo, userId);
        }
        //valida si la categoria fija o custom ya existe y si no, registra una categoria no fija
        public Category crearCategoria(CategoryRegistroDTO dto, Long userId){
            if(categoryRepository.existsByNombreAndUserIsNull(dto.nombre())){
                throw new RuntimeException("Ya existe una categoria default con ese nombre");
            }
            if(categoryRepository.existsByNombreAndUserId(dto.nombre(), userId)){
                throw new RuntimeException("Ya tienes una categoria con ese nombre");
            }
                User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    
                Category nuevaCategoria = new Category();
                nuevaCategoria.setNombre(dto.nombre());
                nuevaCategoria.setTipo(dto.tipo());
                nuevaCategoria.setUser(user);
    
    return categoryRepository.save(nuevaCategoria);

        }

        public Category actualizarCategoria(Long categoriaId, CategoryRegistroDTO dto, Long userId) {

    Category categoria = categoryRepository.findByIdAndUserId(categoriaId, userId)
            .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

    if (categoria.getUser() == null) {
        throw new RuntimeException("No se puede editar una categoria por defecto");
    }

    if (categoryRepository.existsByNombreAndUserIdAndIdNot(dto.nombre(), userId, categoriaId)) {
        throw new RuntimeException("Ya tienes una categoria con ese nombre");
    }

    categoria.setNombre(dto.nombre());
    categoria.setTipo(dto.tipo());

    return categoryRepository.save(categoria);
}

    public void eliminarCategoria(Long categoriaId, Long userId) {

        Category categoria = categoryRepository.findByIdAndUserId(categoriaId, userId)
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

        if (categoria.getUser() == null) {
            throw new RuntimeException("No se puede eliminar una categoria por defecto");
        }

        categoria.setActivo(false);
        categoryRepository.save(categoria);
    }
}

