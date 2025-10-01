package com.gianluca.login_registro.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.gianluca.login_registro.modelos.LoginUsuario;
import com.gianluca.login_registro.modelos.Usuario;
import com.gianluca.login_registro.servicios.ServicioUsuarios;

import jakarta.validation.Valid;


@Controller
public class ControladorUsuarios {

    @Autowired
    private ServicioUsuarios servicioUsuarios;
    public ControladorUsuarios(ServicioUsuarios servicioUsuarios) {
        this.servicioUsuarios = servicioUsuarios;
    }

    @GetMapping("/")
    public String desplegarLoginYRegistro(Model modelo){
        modelo.addAttribute("usuarioRegistro", new Usuario());
        modelo.addAttribute("usuarioLogin", new LoginUsuario());

        return "index";
    } 

    @GetMapping("/inicio")
    public String desplegarInicio(){
        return "inicio";    
    }

    @PostMapping("/procesa/registro")
    public String procesarRegistro(@Valid @ModelAttribute("usuarioRegistro") Usuario nuevoUsuario,
                                   BindingResult validaciones, Model modelo){
    if(validaciones.hasErrors()){
        modelo.addAttribute("usuarioLogin", new LoginUsuario());
        return "index";
    }
    this.servicioUsuarios.agregarUno(nuevoUsuario);
    return "inicio";
    }

    @PostMapping("/procesa/login")
    public String entraSesion(@Valid @ModelAttribute("usuarioLogin") LoginUsuario usuarioLogin,
                              BindingResult validaciones, Model modelo){
    Usuario validandoLogin = this.servicioUsuarios.obtenerUnoPorContraCorreoOUsuario(usuarioLogin.getCorreo(), usuarioLogin.getContrasenia(), usuarioLogin.getNombreUsuario());
    if (validandoLogin == null){
        validaciones.rejectValue("contrasenia", "errorEnContrasenia", "Credenciales incorrectas");
    }
    if (validaciones.hasErrors()){
        modelo.addAttribute("usuarioRegistro", new Usuario());
        return "index";
    }
    return "inicio";
    }
}

