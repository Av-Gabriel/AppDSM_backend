package com.finanzas.backend.service;


import java.util.List;
import org.springframework.stereotype.Service;
import com.finanzas.backend.entity.Category;
import com.finanzas.backend.repository.CategoryRepository;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;

    }
    //mostrar las categorias de un usuario
    public List<Category> obtenerCategoriasUsuario (Long userId){
        return categoryRepository.findByUserIsNullOrUserId(userId);
    }

            
    }

