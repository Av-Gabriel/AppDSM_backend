package com.finanzas.backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.finanzas.backend.entity.*;
import com.finanzas.backend.service.UserService;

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
public ResponseEntity<List<User>> obtenerTodos(){
    List<User> usuarios = userService.obtenerTodos();
    return ResponseEntity.ok(usuarios);
}

// obtener usuario por id
    @GetMapping("/{id}")
    public ResponseEntity<User> obtenerPorId(@PathVariable Long id) {
        return userService.obtenerPorId(id)
                .map(user -> ResponseEntity.ok(user)) // Si existe: HTTP 200 OK
                .orElse(ResponseEntity.notFound().build()); // Si no existe: HTTP 404 Not Found
    }

    // registrar usuario
    @PostMapping
    public ResponseEntity<User> registrarUsuario(@RequestBody User user) {
        User nuevoUsuario = userService.registrarUsuario(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario); // Devuelve HTTP 201 Created
    }

    // eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        userService.eliminarUsuario(id);
        return ResponseEntity.noContent().build(); // Devuelve HTTP 204 No Content
    }
}




