package com.finanzas.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(nullable = false, length = 50)
private String nombre;

@Enumerated(EnumType.STRING)
@Column(nullable = false, length = 10)
private TipoCategoria tipo; //gasto o ingreso

@Column(length = 50)
private String icono;

@Column(length = 20)
private String color;

@Column
private Boolean activo = true;

@ManyToOne
@JoinColumn(name = "user_id", referencedColumnName = "id")
private User user;
}
