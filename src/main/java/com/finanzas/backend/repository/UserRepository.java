package com.finanzas.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.finanzas.backend.entity.User;
import java.util.Optional;


//selfnote: se importa el nombre de la clase correspondiente de entity 
// y el tipo de dato de la llave primaria. User y Long dento de <>

public interface UserRepository extends JpaRepository<User, Long>{
// usando Query Methods para facilitar las consultas

//consulta para encontrar por correo y asi...
Optional<User>findByCorreo(String correo);
Optional<User> findByNombreUsuario(String nombreUsuario);
//boolean consulta si existe el correo o nombre de usuario y que devuelva true o false para agilizar
//en ves de que se este busque un match exacto con findBy
boolean existsByCorreo(String correo);
boolean existexistsByNombreUsuario(String nombreUsuario);

}
