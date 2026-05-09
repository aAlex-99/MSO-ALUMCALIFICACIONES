package com.ajg.MSO_ALUMCALIFICACIONES.service;

import com.ajg.MSO_ALUMCALIFICACIONES.models.request.AlumnoRequest;
import com.ajg.MSO_ALUMCALIFICACIONES.models.response.ResponseAlumno;

public interface IAlumnoService {

    ResponseAlumno procesarAlumno(AlumnoRequest request);

}
