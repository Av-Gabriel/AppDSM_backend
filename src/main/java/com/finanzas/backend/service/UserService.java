package com.finanzas.backend.service;

import java.util.Optional;
import java.util.List;
import org.springframework.stereotype.Service;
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
    public User registrarUsuario(User user) {
        if (userRepository.existsByCorreo(user.getCorreo())) {
            throw new RuntimeException("El correo ya está registrado.");
        }
        if (userRepository.existsByNombreUsuario(user.getNombreUsuario())) {
            throw new RuntimeException("El nombre de usuario ya está en uso.");
        }
        return userRepository.save(user);
    }

    public void eliminarUsuario(Long id) {
        userRepository.deleteById(id);
    }
}
