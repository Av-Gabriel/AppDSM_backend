package com.finanzas.backend.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.finanzas.backend.dto.BudgetEstadoDTO;
import com.finanzas.backend.dto.BudgetRegistroDTO;
import com.finanzas.backend.entity.Budget;
import com.finanzas.backend.entity.Category;
import com.finanzas.backend.entity.User;
import com.finanzas.backend.repository.BudgetRepository;
import com.finanzas.backend.repository.CategoryRepository;
import com.finanzas.backend.repository.TransactionRepository;
import com.finanzas.backend.repository.UserRepository;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public BudgetService(BudgetRepository budgetRepository, CategoryRepository categoryRepository, UserRepository userRepository, TransactionRepository transactionRepository){
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
    }
         
    public Budget crearBudget(BudgetRegistroDTO dto, Long usuarioId){

        //valida que el usuario exista
        User usuario = userRepository.findById(usuarioId).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        //verifica que la categoria existe
        Category categoria = categoryRepository
        .findByIdAndUserIsNullOrUserId(dto.categoriaId(), usuarioId)
        .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
        
        //validacion que no existe un presupuesto en esa categoria
        boolean existeDuplicado = budgetRepository.existsByUserIdAndCategoriaIdAndMesAndAnio(usuarioId, dto.categoriaId(), dto.mes(), dto.anio());
        if(existeDuplicado){
            throw new RuntimeException("Ya existe un presupuesto para esa categoria en ese periodo");
        }

        Budget nuevoBudget = new Budget();
        nuevoBudget.setMontoLimite(dto.montoLimite());
        nuevoBudget.setMes(dto.mes());
        nuevoBudget.setAnio(dto.anio());
        nuevoBudget.setUser(usuario);
        nuevoBudget.setCategoria(categoria);

        return budgetRepository.save(nuevoBudget);
    }

        //eliminar budget
    public void eliminarBudget(Long budgetId, Long userId){
            //buscamos el presupuesto
            Budget budget = budgetRepository.findById(budgetId).orElseThrow(() -> new RuntimeException("Presupuesto no encontrado"));
            
            //validamos si el presupuesto pertenece al usuario
            //si el budget no le pertenece al usuario con su id y compara a userId
            if(!budget.getUser().getId().equals(userId)){
                throw new RuntimeException("Este presupuesto no te pertenece");
            }

            budgetRepository.deleteById(budgetId);
        }

            //actualizar budget
    public Budget actualizarBudget(Long budgetId, BudgetRegistroDTO dto, Long userId){
        //buscar budget existente
         Budget budget = budgetRepository.findById(budgetId).orElseThrow(() -> new RuntimeException("Presupuesto no encontrado"));   
            //validamos si el presupuesto pertenece al usuario
            //si el budget no le pertenece al usuario con su id y compara a userId
            if(!budget.getUser().getId().equals(userId)){
                throw new RuntimeException("Este presupuesto no te pertenece");
            }

            //valida la categoria nueva (puede ser la misma o distinta)
            Category categoria = categoryRepository
            .findByIdAndUserIsNullOrUserId(dto.categoriaId(), userId)
            .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
            
            //aqui valida si hay duplicado excluyendo este mismo de la busqueda
            boolean existeDuplicado = budgetRepository.existsByUserIdAndCategoriaIdAndMesAndAnioAndIdNot(
            userId, dto.categoriaId(), dto.mes(), dto.anio(), budgetId);

            if (existeDuplicado) {
            throw new RuntimeException("Ya existe un presupuesto para esa categoría en ese período");
    }
            budget.setMontoLimite(dto.montoLimite());
            budget.setMes(dto.mes());
            budget.setAnio(dto.anio());
            budget.setCategoria(categoria);
            return budgetRepository.save(budget);
    }    

    public BudgetEstadoDTO calcularEstadoPresupuesto(Long budgetId){
        //busca el presupuesto
        Budget budget = budgetRepository.findById(budgetId).orElseThrow(()-> new RuntimeException("Presupuesto no encontrado"));
        //calcula cuando se gasto
        BigDecimal gastado = transactionRepository.sumaDeGastosPorCategoria(budget.getUser().getId(), 
        budget.getCategoria().getId(), 
        budget.getMes(), 
        budget.getAnio());
        //hace la resta para obtener el monto disponible
        BigDecimal disponible = budget.getMontoLimite().subtract(gastado);

        return new BudgetEstadoDTO(budget.getId(), 
        budget.getCategoria().getNombre(), 
        budget.getMontoLimite(), 
        gastado, 
        disponible);
    }

    //obtener presupuestos de un usuario
    public List<Budget> obtenerPresupuestosDeUsuario(Long userId) {
        if (!userRepository.existsById(userId)) {
        throw new RuntimeException("Usuario no encontrado");
    }
        return budgetRepository.findByUserId(userId);
}
}



