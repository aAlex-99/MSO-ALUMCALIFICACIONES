package com.ajg.MSO_ALUMCALIFICACIONES.models.request;
import lombok.Data;

@Data
public class AlumnoRequest {

	private String matricula;
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String curp;
    private Integer grado;
    private String grupo;
  
}

