package com.finanzas.backend.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.finanzas.backend.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{
    List<Transaction> findByUserId(Long userId);

    Optional<Transaction> findByIdAndUserId(Long id, Long userId);

    //consulta para obtener la suma del monto de todas las transacciones del usuario en una categoria, este mes este anio
    @Query("SELECT COALESCE(SUM(t.monto),0) FROM Transaction t "+
        "WHERE t.user.id = :userId " +
        "AND t.categoria.id = :categoriaId " +
        "AND MONTH(t.fecha) = :mes " +
        "AND YEAR(t.fecha) = :anio")
    BigDecimal sumaDeGastosPorCategoria(
        @Param("userId") Long userId,
        @Param("categoriaId") Long categoriaId,
        @Param("mes") Integer mes,
        @Param("anio") Integer anio
    );
}
