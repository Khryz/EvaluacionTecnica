package com.evaluaciontecnica.EvaluacionTecnica.services;

import com.evaluaciontecnica.EvaluacionTecnica.beans.pokemon.RespuestaDittoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PokemonService {
    @Autowired
    private RestTemplate restTemplate;

    public RespuestaDittoDTO consultaPokemonDitto() {
        RespuestaDittoDTO respuesta = consumeServicioExternoPokemon();

        return respuesta;
    }

    private RespuestaDittoDTO consumeServicioExternoPokemon() {
        String url = "https://pokeapi.co/api/v2/pokemon/ditto";

        ResponseEntity<RespuestaDittoDTO> response = restTemplate.getForEntity(url, RespuestaDittoDTO.class);

        return response.getBody();
    }
}
