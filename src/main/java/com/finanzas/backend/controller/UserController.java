package com.finanzas.backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import com.finanzas.backend.dto.UserRegistroDTO;
import com.finanzas.backend.dto.UserResponseDTO;
import com.finanzas.backend.entity.*;
import com.finanzas.backend.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/users")
public class UserController {

private final UserService userService;

public UserController(UserService userService){
    this.userService = userService;
}
//obtener todos los usuarios
@GetMapping
public ResponseEntity<List<UserResponseDTO>> obtenerTodos(){
    List<User> usuarios = userService.obtenerTodos();
    List<UserResponseDTO> dtoUsuarios = usuarios.stream().map(user -> new UserResponseDTO(user)).toList();
    return ResponseEntity.ok(dtoUsuarios);

}

// obtener usuario por id
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> obtenerPorId(@PathVariable Long id) {
        return userService.obtenerPorId(id)
        .map(user -> new UserResponseDTO(user))
        .map(dtoId -> ResponseEntity.ok(dtoId))
        .orElse(ResponseEntity.notFound()
        .build());
    }

    // registrar usuario
    @PostMapping
    public ResponseEntity<UserResponseDTO> registrarUsuario(@Valid @RequestBody UserRegistroDTO userdto) {
        User nuevoUsuario = userService.registrarUsuario(userdto);
        UserResponseDTO dtoRespuesta = new UserResponseDTO(nuevoUsuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(dtoRespuesta); // Devuelve HTTP 201 Created
    }

    // eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        userService.eliminarUsuario(id);
        return ResponseEntity.noContent().build(); // Devuelve HTTP 204 No Content
    }
}




