package com.evaluaciontecnica.EvaluacionTecnica.aspectos;

import com.evaluaciontecnica.EvaluacionTecnica.services.BitacoraServicio;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class GeneralAspecto {
    @Autowired
    private BitacoraServicio bitacoraServicio;
    private final ObjectMapper mapper = new ObjectMapper();

    //@Around("execution(* com.evaluacion.controllers.CatalogoControlador.*(..))")
    @Around("within(@org.springframework.web.bind.annotation.RestController *)")
    public Object logController(ProceedingJoinPoint pjp) throws Throwable {

        String metodo = pjp.getSignature().toShortString();
        String clase = pjp.getTarget().getClass().getSimpleName();
        String payload = "";

        try {
            payload = mapper.writeValueAsString(pjp.getArgs());
        } catch (Exception ignored) {}

        try {
            Object result = pjp.proceed();

            bitacoraServicio.registrarEvento(clase, metodo, payload, "OK", null);

            return result;

        } catch (Exception e) {

            bitacoraServicio.registrarEvento(clase, metodo, payload, "ERROR", e.getMessage());

            throw e;
        }
    }
}
