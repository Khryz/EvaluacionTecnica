package com.evaluaciontecnica.EvaluacionTecnica.daos;

import com.evaluaciontecnica.EvaluacionTecnica.entidades.UsuarioEntidad;
import com.evaluaciontecnica.EvaluacionTecnica.repositories.Usuariorepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CatalogoDAO {
    @Autowired
    private Usuariorepositorio usuariorepositorio;

    public boolean validaExistenciaCatalogo() {
        try{
            Long encontrados = usuariorepositorio.count();
            if(encontrados > 0){
                return true;
            }else{
                return false;
            }
        } catch(Exception ex) {
            return false;
        }
    }

    public void insertaInformacionBD(List<UsuarioEntidad> lista) {
        usuariorepositorio.saveAll(lista);
    }

    public List<UsuarioEntidad> consultaCatalogo() {
        List<UsuarioEntidad> respuesta = usuariorepositorio.findAll();

        return respuesta;
    }

    public List<UsuarioEntidad> consultaCatalogoPorNombre(String nombre) {
        List<UsuarioEntidad> respuesta = usuariorepositorio.findByNombre(nombre);

        return respuesta;
    }
}
