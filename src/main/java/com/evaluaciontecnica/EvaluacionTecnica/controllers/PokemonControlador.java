package com.evaluaciontecnica.EvaluacionTecnica.controllers;

import com.evaluaciontecnica.EvaluacionTecnica.beans.RespuestaGeneralDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.pokemon.RespuestaDittoDTO;
import com.evaluaciontecnica.EvaluacionTecnica.services.PokemonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/evaluacion")
public class PokemonControlador {
    @Autowired
    private PokemonService pokemonService;

    @Operation(
        summary = "Servicio que consulta la informacion de un servicio publico de pokemon.",
        description = "Retorna al front una lista de caracteristicas de un pokemon."
    )
    @ApiResponses(
        {
            @ApiResponse(responseCode = "200", description = "Devuelve una lista de especificaciones del pokemon ditto."),
            @ApiResponse(responseCode = "401", description = "El servicio presentó un error inseperado."),
            @ApiResponse(responseCode = "500", description = "Hubo un error al consumir el servicio.")
        }
    )
    @GetMapping("/consulta-pokemon-ditto")
    public ResponseEntity<RespuestaGeneralDTO> consultaPokemon(){

        RespuestaDittoDTO resultado = pokemonService.consultaPokemonDitto();

        return ResponseEntity.ok(RespuestaGeneralDTO.builder()
            .setResultado(resultado)
            .build());
    }
}
