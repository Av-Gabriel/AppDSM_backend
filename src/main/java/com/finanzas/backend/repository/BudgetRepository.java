package com.finanzas.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finanzas.backend.entity.Budget;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

}
