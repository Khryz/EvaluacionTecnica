package com.evaluaciontecnica.EvaluacionTecnica.excepciones;

import java.util.List;

public class ValidationException extends Exception{
    private List<String> violations;

    public List<String> getViolations() {
        return violations;
    }

    public void setViolations(List<String> violations) {
        this.violations = violations;
    }
}
