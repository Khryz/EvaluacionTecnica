package com.evaluaciontecnica.EvaluacionTecnica.controllers;

import com.evaluaciontecnica.EvaluacionTecnica.beans.RespuestaGeneralDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.cifrado.CifradoRequestDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.cifrado.CifradoRespuestaDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.cifrado.DescifraCadenaRequestDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.cifrado.DescifradoResponseDTO;
import com.evaluaciontecnica.EvaluacionTecnica.services.CifradoService;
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
public class CifradoControlador {
    @Autowired
    private CifradoService cifradoService;

    @Operation(
        summary = "Servicio que cifra una cadena cualquiera en AES256.",
        description = "Retorna una cadena cifrada al front."
    )
    @ApiResponses(
        {
            @ApiResponse(responseCode = "200", description = "Devuelve una cadena cifrada y la llave para descifrarla."),
            @ApiResponse(responseCode = "401", description = "El servicio presentó un error inseperado."),
            @ApiResponse(responseCode = "500", description = "Hubo un error al consumir el servicio.")
        }
    )
    @PostMapping("/cifrar-cadena")
    public ResponseEntity<RespuestaGeneralDTO> cifraCadena(@RequestBody @Valid CifradoRequestDTO requestDTO) throws Exception {
        CifradoRespuestaDTO resultado = cifradoService.cifrainformacion(requestDTO.getCadena());

        return ResponseEntity.ok(RespuestaGeneralDTO.builder()
            .setResultado(resultado)
            .build());
    }




    @Operation(
        summary = "Servicio que descifra una cadena AES256 a travez de su llave.",
        description = "Retorna la cadena descifrada al front."
    )
    @ApiResponses(
        {
            @ApiResponse(responseCode = "200", description = "Devuelve una cadena descifrada al front."),
            @ApiResponse(responseCode = "401", description = "El servicio presentó un error inseperado."),
            @ApiResponse(responseCode = "500", description = "Hubo un error al consumir el servicio.")
        }
    )
    @PostMapping("/descifrar-cadena")
    public ResponseEntity<RespuestaGeneralDTO> descifraCadena(@RequestBody @Valid DescifraCadenaRequestDTO requestDTO) throws Exception {
        DescifradoResponseDTO resultado = cifradoService.descifraInformacion(requestDTO);

        return ResponseEntity.ok(RespuestaGeneralDTO.builder()
            .setResultado(resultado)
            .build());
    }
}
