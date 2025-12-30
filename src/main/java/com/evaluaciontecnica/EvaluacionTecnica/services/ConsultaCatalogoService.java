package com.evaluaciontecnica.EvaluacionTecnica.services;

import com.evaluaciontecnica.EvaluacionTecnica.beans.usuarios.RequestUsuarioDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.usuarios.ResponseUsuarioDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.usuarios.UsuariosExternoResponseDTO;
import com.evaluaciontecnica.EvaluacionTecnica.daos.CatalogoDAO;
import com.evaluaciontecnica.EvaluacionTecnica.entidades.UsuarioEntidad;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ConsultaCatalogoService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ConsultaCatalogoService.class);
    @Autowired
    private CatalogoDAO catalogoDAO;
    @Autowired
    private RestTemplate restTemplate;

    public void insertaCatalogo() {
        boolean existe = catalogoDAO.validaExistenciaCatalogo();

        if(existe){
            LOGGER.info("La BD ya existe: {}", existe);
        } else {
            List<UsuariosExternoResponseDTO> lista = consultainformacionApiExternaUsuarios();
            List<UsuarioEntidad> listaEntidad = generaListaUsuarioEntidad(lista);

            catalogoDAO.insertaInformacionBD(listaEntidad);
            LOGGER.info("La BD ahora existe");
        }
    }

    private List<UsuarioEntidad> generaListaUsuarioEntidad(List<UsuariosExternoResponseDTO> lista) {
        List<UsuarioEntidad> entidades = new ArrayList<>();
        UsuarioEntidad usuarioEntidad = null;

        for(int i = 0; i< lista.size(); i++){
            usuarioEntidad = new UsuarioEntidad();
            usuarioEntidad.setId(lista.get(i).getId());
            usuarioEntidad.setNombre(lista.get(i).getName());
            usuarioEntidad.setUsuario(lista.get(i).getUsername());
            usuarioEntidad.setCorreo(lista.get(i).getEmail());

            entidades.add(usuarioEntidad);
        }

        return entidades;
    }

    private List<UsuariosExternoResponseDTO> consultainformacionApiExternaUsuarios() {
        String url = "https://jsonplaceholder.typicode.com/users";

        ResponseEntity<UsuariosExternoResponseDTO[]> response = restTemplate.getForEntity(url, UsuariosExternoResponseDTO[].class);

        return Arrays.asList(response.getBody());
    }

    public Object consultaCatalogo(RequestUsuarioDTO usuario) {
        List<ResponseUsuarioDTO> listaRespuesta = null;
        if(usuario.getNombre().isBlank()){
            // devuelve el arreglo completo
            List<UsuarioEntidad> respuesta = catalogoDAO.consultaCatalogo();

            listaRespuesta = generaResponseCatalogo(respuesta);


        } else {
            // devuelve filtro por nombre
            List<UsuarioEntidad> respuesta = catalogoDAO.consultaCatalogoPorNombre(usuario.getNombre());

            if(respuesta.size() <= 0){
                return "¡No se encontraron usuarios!";
            } else {
                listaRespuesta = generaResponseCatalogo(respuesta);
            }
        }

        return listaRespuesta;
    }

    private List<ResponseUsuarioDTO> generaResponseCatalogo(List<UsuarioEntidad> respuesta) {
        List<ResponseUsuarioDTO> listaRespuesta = new ArrayList<>();


        for(int i=0; i<respuesta.size(); i++){
            ResponseUsuarioDTO usuarioDTO = new ResponseUsuarioDTO();

            BeanUtils.copyProperties(respuesta.get(i), usuarioDTO);

            listaRespuesta.add(usuarioDTO);
        }

        return listaRespuesta;
    }
}
