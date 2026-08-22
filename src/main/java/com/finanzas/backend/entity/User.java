package com.finanzas.backend.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


// entidades, use @column para evitar ej en correo que hubieran duplicados, etc
//se repite en todas las clases de entidad
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor


public class User {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@NotBlank(message = "El nombre no puede estar vacio")
@Size(min = 2, max = 100)
@Column(nullable = false, length = 100)
private String nombre;

@NotBlank(message = "El apellido no puede estar vacio")
@Size(min = 2, max = 100)
@Column(nullable = false, length = 100)
private String apellido;

@NotBlank(message = "El nombre de usuario no puede estar vacio")
@Size(min = 2, max = 50)
@Column(name = "nombre_usuario", nullable = false, unique = true, length = 50)
private String nombreUsuario;

@NotBlank(message = "El email no puede estar vacio")
@Email(message = "El email debe tener un formato correcto")
@Column(nullable = false, unique = true, length = 100)
private String correo;

@NotBlank(message = "La contraseña no puede estar vacio")
@Size(min = 4, max = 30)
@Column(nullable = false, length = 100)
private String contrasena;

@Column(name = "fecha_nacimiento")
private LocalDate fechaNacimiento;

@Column(name = "created_at", updatable = false)
private LocalDateTime createdAt;

@PrePersist
protected void onCreate(){
    this.createdAt = LocalDateTime.now();
}
}
