package com.finanzas.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finanzas.backend.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{

}
