package com.evaluaciontecnica.EvaluacionTecnica.excepciones;

import com.evaluaciontecnica.EvaluacionTecnica.beans.RespuestaGeneralDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestControllerAdvice
public class ExcepcionGlobal {

    @ExceptionHandler(ExcepcionPersonalizada.class)
    public ResponseEntity<RespuestaGeneralDTO> excepcionPersonalizada(ExcepcionPersonalizada ex){
        RespuestaGeneralDTO respuestaGeneralDTO = new RespuestaGeneralDTO();

        respuestaGeneralDTO.setMensaje(ex.getMessage());
        respuestaGeneralDTO.setDetalles(Arrays.asList(ex.getMessage()));

        return ResponseEntity.status(404).body(respuestaGeneralDTO);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<RespuestaGeneralDTO> excepcionDeValidacion(ValidationException ex){
        RespuestaGeneralDTO respuestaGeneralDTO = new RespuestaGeneralDTO();

        respuestaGeneralDTO.setMensaje("Parametros no validos");
        respuestaGeneralDTO.setDetalles(ex.getViolations());

        return ResponseEntity.status(404).body(respuestaGeneralDTO);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespuestaGeneralDTO> validationException(MethodArgumentNotValidException e){
        RespuestaGeneralDTO respuestaGeneralDTO = new RespuestaGeneralDTO();

        respuestaGeneralDTO.setMensaje("Parametros no validos");

        List<String> errors = new ArrayList<>();
        e.getBindingResult().getAllErrors().stream().forEach(err -> {
            errors.add(err.getDefaultMessage());
        });

        respuestaGeneralDTO.setDetalles(errors);

        return ResponseEntity.status(404).body(respuestaGeneralDTO);
    }
}
