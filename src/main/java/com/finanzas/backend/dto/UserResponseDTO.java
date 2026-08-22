package com.finanzas.backend.dto;
import com.finanzas.backend.entity.*;


public record UserResponseDTO(Long id, String nombre, String apellido, String correo) 

{
    //extra constructor arma el dto, recibe user de Entity
    public UserResponseDTO(User user){
        this(user.getId(), user.getNombre(), user.getApellido(), user.getCorreo());
    }
}
