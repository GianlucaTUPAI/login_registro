package com.gianluca.login_registro.repositorios;
import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.gianluca.login_registro.modelos.Usuario;


@Repository
public interface RepositorioUsuarios extends CrudRepository<Usuario, Long> {

    List <Usuario> findAll();

    Usuario findByCorreo(String correo);
    Usuario findByNombreUsuario(String nombreUsuario);
}
