package com.evaluaciontecnica.EvaluacionTecnica.controllers;

import com.evaluaciontecnica.EvaluacionTecnica.beans.RespuestaGeneralDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.usuarios.RequestUsuarioDTO;
import com.evaluaciontecnica.EvaluacionTecnica.services.ConsultaCatalogoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/evaluacion")
public class CatalogoControlador {
    @Autowired
    private ConsultaCatalogoService consultaCatalogoService;

    @Operation(
        summary = "Servicio que consulta la informacion de un catalogo de usuarios",
        description = "Retorna una lista de usuarios si el request NO va en blanco"
    )
    @ApiResponses(
        {
            @ApiResponse(responseCode = "200", description = "Se devuelve la lista de usuarios."),
            @ApiResponse(responseCode = "401", description = "El servicio presentó un error inseperado."),
            @ApiResponse(responseCode = "500", description = "Hubo un error al consumir el servicio.")
        }
    )
    @PostMapping("/consulta-catalogo")
    public ResponseEntity<RespuestaGeneralDTO> consultaCatalogoUsuarios(
        @Valid
        @RequestBody
        RequestUsuarioDTO usuario){

        consultaCatalogoService.insertaCatalogo();

        Object resultado = consultaCatalogoService.consultaCatalogo(usuario);

        return ResponseEntity.ok(RespuestaGeneralDTO.builder()
            .setResultado(resultado)
            .build());
    }
}
