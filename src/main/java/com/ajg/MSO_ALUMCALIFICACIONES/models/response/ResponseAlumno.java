package com.ajg.MSO_ALUMCALIFICACIONES.models.response;

import com.ajg.MSO_ALUMCALIFICACIONES.constants.Alumno;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseAlumno {

    private int status;
    private String mensaje;
    private Alumno alumno;

}

