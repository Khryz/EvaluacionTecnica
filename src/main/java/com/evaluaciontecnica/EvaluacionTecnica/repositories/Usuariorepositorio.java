package com.evaluaciontecnica.EvaluacionTecnica.repositories;

import com.evaluaciontecnica.EvaluacionTecnica.entidades.UsuarioEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Usuariorepositorio extends JpaRepository<UsuarioEntidad, Long> {
    List<UsuarioEntidad> findByNombre(String nombre);
}
