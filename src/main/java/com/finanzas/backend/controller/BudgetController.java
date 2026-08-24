package com.finanzas.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finanzas.backend.dto.BudgetEstadoDTO;
import com.finanzas.backend.dto.BudgetRegistroDTO;
import com.finanzas.backend.dto.BudgetResponseDTO;
import com.finanzas.backend.entity.Budget;
import com.finanzas.backend.service.BudgetService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    // crear presupuesto
    @PostMapping
    public ResponseEntity<BudgetResponseDTO> crearBudget(
            @Valid @RequestBody BudgetRegistroDTO dto,
            @RequestParam Long userId) {

        Budget nuevoBudget = budgetService.crearBudget(dto, userId);
        BudgetResponseDTO respuesta = new BudgetResponseDTO(nuevoBudget);

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    // obtener presupuestos de un usuario
    @GetMapping
    public ResponseEntity<List<BudgetResponseDTO>> obtenerBudgets(
            @RequestParam Long userId) {

        List<Budget> budgets = budgetService.obtenerPresupuestosDeUsuario(userId);
        List<BudgetResponseDTO> dtos = budgets.stream()
                .map(BudgetResponseDTO::new)
                .toList();

        return ResponseEntity.ok(dtos);
    }

    // obtener el estado (asignado, gastado, disponible) de un presupuesto puntual
        @GetMapping("/{budgetId}/estado")
        public ResponseEntity<BudgetEstadoDTO> obtenerEstado(@PathVariable Long budgetId) {
            BudgetEstadoDTO estado = budgetService.calcularEstadoPresupuesto(budgetId);
            return ResponseEntity.ok(estado);
        }

    // actualizar presupuesto
    @PutMapping
    public ResponseEntity<BudgetResponseDTO> actualizarBudget(
            @Valid @RequestBody BudgetRegistroDTO dto,
            @RequestParam Long budgetId,
            @RequestParam Long userId) {

        Budget budget = budgetService.actualizarBudget(budgetId, dto, userId);
        BudgetResponseDTO respuesta = new BudgetResponseDTO(budget);

        return ResponseEntity.ok(respuesta);
    }

    // eliminar presupuesto
    @DeleteMapping
    public ResponseEntity<Void> eliminarBudget(
            @RequestParam Long budgetId,
            @RequestParam Long userId) {

        budgetService.eliminarBudget(budgetId, userId);

        return ResponseEntity.noContent().build();
    }
}