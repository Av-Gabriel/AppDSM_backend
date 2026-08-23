package com.finanzas.backend.service;

import java.util.Optional;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.finanzas.backend.dto.UserRegistroDTO;
import com.finanzas.backend.entity.User;
import com.finanzas.backend.repository.UserRepository;

@Service
public class UserService {
private final PasswordEncoder passwordEncoder;
private final UserRepository userRepository;


public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
}

public List<User> obtenerTodos(){
    return userRepository.findAll();
}
        //buscar usuario por id
        public Optional<User> obtenerPorId(Long id) {
        return userRepository.findById(id);
    }  
    
    //registrar usuario
        //cambiar RunTimeException
    public User registrarUsuario(UserRegistroDTO userdto) {
        //validacion primero
        if(userRepository.existsByCorreo(userdto.correo())){
            throw new RuntimeException("El correo ya esta registrado.");
        }
        if (userRepository.existsByNombreUsuario(userdto.nombreUsuario())) {
            throw new RuntimeException("El nombre de usuario ya esta en uso");
        }
        User nuevoUsuario = new User();
        nuevoUsuario.setNombre(userdto.nombre());
        nuevoUsuario.setApellido(userdto.apellido());
        nuevoUsuario.setNombreUsuario(userdto.nombreUsuario());
        nuevoUsuario.setCorreo(userdto.correo());
        nuevoUsuario.setFechaNacimiento(userdto.fechaNacimiento());

        String userPassword = passwordEncoder.encode(userdto.contrasena());
        nuevoUsuario.setContrasena(userPassword);

        return userRepository.save(nuevoUsuario);
    }
        //eliminar usuario
    public void eliminarUsuario(Long id) {
        userRepository.deleteById(id);
    }
}
