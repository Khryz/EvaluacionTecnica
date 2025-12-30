package com.evaluaciontecnica.EvaluacionTecnica.beans.login;

import jakarta.validation.constraints.NotNull;

public class LoginRequestDTO {
    @NotNull(message = "El campo \"usuario\" es requerido")
    public String usuario;
    @NotNull(message = "El campo \"contrasenia\" es requerido")
    public String contrasenia;

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
}
