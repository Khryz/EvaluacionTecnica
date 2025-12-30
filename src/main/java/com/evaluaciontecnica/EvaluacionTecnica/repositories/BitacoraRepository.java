package com.evaluaciontecnica.EvaluacionTecnica.repositories;

import com.evaluaciontecnica.EvaluacionTecnica.entidades.AspectoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BitacoraRepository extends JpaRepository<AspectoEntidad, Long> {

}
