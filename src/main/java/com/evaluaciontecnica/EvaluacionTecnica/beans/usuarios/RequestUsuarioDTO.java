package com.evaluaciontecnica.EvaluacionTecnica.beans.usuarios;

import jakarta.validation.constraints.NotNull;

public class RequestUsuarioDTO {
    @NotNull(message = "El campo nombre es requerido")
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
