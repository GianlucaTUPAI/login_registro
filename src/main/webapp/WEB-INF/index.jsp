<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login y Registro</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
    <div class="container">
        <!---- Formulario de Registro ---->
        <div>
            <h2>Registro</h2>
            <form:form action="/procesa/registro" method="POST" modelAttribute="usuarioRegistro">
                <div>
                    <label>Nombre de usuario:</label>
                    <form:input path="nombreUsuario"/>
                    <span><form:errors path="nombreUsuario"/></span>
                </div>
                <div>
                    <label>Contraseña:</label>
                    <form:password path="contrasenia"/>
                    <span><form:errors path="contrasenia"/></span>
                </div>
                <div >
                    <label>Confirmar contraseña:</label>
                    <form:password path="confirmarContrasenia"/>
                    <span><form:errors path="confirmarContrasenia"/></span>
                </div>
                <div>
                    <label>Correo:</label>
                    <form:input path="correo"/>
                    <span><form:errors path="correo"/></span>
                </div>
                <div>
                    <label>Nombre:</label>
                    <form:input path="nombreReal"/>
                    <span><form:errors path="nombreReal"/></span>
                </div>
                <div>
                    <label>Apellido:</label>
                    <form:input path="apellido"/>
                    <span><form:errors path="apellido"/></span>
                </div>
                <div>
                    <label>Fecha de nacimiento:</label>
                    <form:input type="date" path="fechaNacimiento"/>
                    <span><form:errors path="fechaNacimiento"/></span>
                </div>
                <button type="submit">Registrarse</button>
            </form:form>
        </div>

        <!---- Formulario de Login ---->
        <div>
            <h2>Login</h2>
            <form:form action="/procesa/login" method="POST" modelAttribute="usuarioLogin">
                <div>
                    <label>Correo:</label>
                    <form:input path="correo"/>
                    <span><form:errors path="correo"/></span>
                </div>
                <div>
                    <label>Nombre de usuario:</label>
                    <form:input path="nombreUsuario"/>
                    <span><form:errors path="nombreUsuario"/></span>
                </div>
                <div>
                    <label>Contraseña:</label>
                    <form:input type="password" path="contrasenia"/>
                    <span><form:errors path="contrasenia"/></span>
                </div>
                <button type="submit">Iniciar Sesión</button>
            </form:form>
        </div>
    </div>
</body>
</html>