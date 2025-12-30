package com.evaluaciontecnica.EvaluacionTecnica.services;

import com.evaluaciontecnica.EvaluacionTecnica.entidades.AspectoEntidad;
import com.evaluaciontecnica.EvaluacionTecnica.repositories.BitacoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BitacoraServicio {
    @Autowired
    private BitacoraRepository bitacoraRepository;

    public void registrarEvento(String servicio, String metodo, String payload, String resultado, String detalleError){
        AspectoEntidad aspectoEntidad = new AspectoEntidad();

        aspectoEntidad.setMetodo(metodo);
        aspectoEntidad.setServicio(servicio);
        aspectoEntidad.setPayload(payload);
        aspectoEntidad.setResultado(resultado);
        aspectoEntidad.setDetalleError(detalleError);
        aspectoEntidad.setFecha(LocalDateTime.now());

        bitacoraRepository.save(aspectoEntidad);
    }
}
