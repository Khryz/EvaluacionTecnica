package com.evaluaciontecnica.EvaluacionTecnica.beans.cifrado;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DescifraCadenaRequestDTO {
    @NotNull(message = "El campo cadenaCifrada es requerido")
    @NotBlank(message = "El campo cadenaCifrada es requerido")
    private String cadenaCifrada;

    public String getCadenaCifrada() {
        return cadenaCifrada;
    }

    public void setCadenaCifrada(String cadenaCifrada) {
        this.cadenaCifrada = cadenaCifrada;
    }
}
