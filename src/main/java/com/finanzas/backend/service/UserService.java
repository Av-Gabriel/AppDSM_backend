package com.finanzas.backend.service;

import java.util.Optional;
import java.util.List;
import org.springframework.stereotype.Service;

import com.finanzas.backend.dto.UserRegistroDTO;
import com.finanzas.backend.entity.User;
import com.finanzas.backend.repository.UserRepository;

@Service
public class UserService {
private final UserRepository userRepository;

public UserService(UserRepository userRepository){
    this.userRepository = userRepository;
}

public List<User> obtenerTodos(){
    return userRepository.findAll();
}

public Optional<User> obtenerPorId(Long id) {
        return userRepository.findById(id);
    }
        //cambiar RunTimeException
    public User registrarUsuario(UserRegistroDTO userdto) {
        User nuevoUsuario = new User();
        nuevoUsuario.setNombre(userdto.nombre());
        nuevoUsuario.setApellido(userdto.apellido());
        nuevoUsuario.setNombreUsuario(userdto.nombreUsuario());
        nuevoUsuario.setCorreo(userdto.correo());
        nuevoUsuario.setContrasena(userdto.contrasena());
        nuevoUsuario.setFechaNacimiento(userdto.fechaNacimiento());
        if (userRepository.existsByCorreo(userdto.correo())) {
            throw new RuntimeException("El correo ya está registrado.");
        }
        if (userRepository.existsByNombreUsuario(userdto.nombreUsuario())) {
            throw new RuntimeException("El nombre de usuario ya está en uso.");
        }
        return userRepository.save(nuevoUsuario);
    }

    public void eliminarUsuario(Long id) {
        userRepository.deleteById(id);
    }
}
