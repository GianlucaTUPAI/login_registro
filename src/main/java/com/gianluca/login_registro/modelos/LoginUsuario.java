package com.gianluca.login_registro.modelos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class LoginUsuario {
    @Email(message="El email no está registrado")
    private String correo;

    @Size(min=3, max=15, message="El nombre de usuario es incorrecto")
    private String nombreUsuario;

    @Size(min=8, max=100, message="La contraseña debe tener minimo 8 caracteres y maximo 100 caracteres")
    private String contrasenia;

    public LoginUsuario(){}

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
}
