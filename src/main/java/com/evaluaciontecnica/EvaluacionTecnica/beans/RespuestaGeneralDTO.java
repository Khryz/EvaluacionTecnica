package com.evaluaciontecnica.EvaluacionTecnica.beans;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RespuestaGeneralDTO {
  private String mensaje = "Operación Exitosa.";
  private Object resultado;
  private String info = "Evaluacion - " + new SimpleDateFormat("yyyy.MM.dd HH:mm:ss").format(new Date());
  private List<String> detalles;

  public RespuestaGeneralDTO() {
  }

  public RespuestaGeneralDTO(String mensaje, Object resultado, String info, List<String> detalles) {
    this.mensaje = mensaje;
    this.resultado = resultado;
    this.info = info;
    this.detalles = detalles;
  }

  public List<String> getDetalles() {
    return detalles;
  }

  public void setDetalles(List<String> detalles) {
    this.detalles = detalles;
  }

  public String getMensaje() {
    return mensaje;
  }

  public void setMensaje(String mensaje) {
    this.mensaje = mensaje;
  }

  public Object getResultado() {
    return resultado;
  }

  public void setResultado(Object resultado) {
    this.resultado = resultado;
  }

  public String getInfo() {
    return info;
  }

  public void setInfo(String info) {
    this.info = info;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private String mensaje = "Operación Exitosa.";
    private Object resultado;
    private String info = "Evaluacion - " + new SimpleDateFormat("yyyy.MM.dd HH:mm:ss").format(new Date());
    private List<String> detalles;

    public Builder setMensaje(String mensaje) {
      this.mensaje = mensaje;
      return this;
    }

    public Builder setResultado(Object resultado) {
      this.resultado = resultado;
      return this;
    }

    public Builder setInfo(String info) {
      this.info = info;
      return this;
    }

    public Builder setDetalles(List<String> detalles) {
      this.detalles = detalles;
      return this;
    }

    public RespuestaGeneralDTO build() {
      return new RespuestaGeneralDTO(this.mensaje, this.resultado, this.info, this.detalles);
    }
  }
}
