package com.finanzas.backend.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Positive
@Column(nullable = false, precision = 10, scale = 2)
private BigDecimal monto;

@Column(nullable = false)
private LocalDateTime fecha;

@Enumerated(EnumType.STRING)
@Column(nullable = false, length = 10)
private TipoCategoria tipo; //gasto o monto

@Size(max = 255)
@Column(columnDefinition = "TEXT")
private String descripcion;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "usuario_id", nullable = false)
private User user;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "categoria_id", nullable = false)
private Category categoria;

@Column(name = "created_at")
private LocalDateTime createdAt;

@PrePersist
protected void onCreate(){
this.createdAt = LocalDateTime.now();
}
}
