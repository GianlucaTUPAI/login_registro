package com.gianluca.login_registro.servicios;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gianluca.login_registro.modelos.Usuario;
import com.gianluca.login_registro.repositorios.RepositorioUsuarios;

@Service
public class ServicioUsuarios {
    @Autowired
    private RepositorioUsuarios repositorioUsuarios;

    public ServicioUsuarios(RepositorioUsuarios repositorioUsuarios) {
        this.repositorioUsuarios = repositorioUsuarios;
    }

    public Usuario agregarUno(Usuario usuario) {
    String contraEncriptada = BCrypt.hashpw(usuario.getContrasenia(), BCrypt.gensalt());
    usuario.setContrasenia(contraEncriptada);
        return repositorioUsuarios.save(usuario);
    }

    public Usuario obtenerUnoPorContraCorreoOUsuario(String correo, String contrasenia, String nombreUsuario) {
        Usuario usuario = this.repositorioUsuarios.findByCorreo(correo);

        if (usuario == null) {
            usuario = this.repositorioUsuarios.findByNombreUsuario(nombreUsuario);
            
            if (usuario == null) {
                return null;
            }
        }
        if (usuario != null && BCrypt.checkpw(contrasenia, usuario.getContrasenia())){

            return usuario;
        }
        return null;
    }
}
