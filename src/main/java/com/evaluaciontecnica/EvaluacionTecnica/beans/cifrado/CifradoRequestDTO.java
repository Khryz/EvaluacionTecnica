package com.evaluaciontecnica.EvaluacionTecnica.beans.cifrado;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CifradoRequestDTO {
    @NotNull(message = "El campo cadena es requerido")
    @NotBlank(message = "El campo cadena es requerido")
    private String cadena;

    public String getCadena() {
        return cadena;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }
}
