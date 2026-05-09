package com.ajg.MSO_ALUMCALIFICACIONES.componets.mapper;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.ajg.MSO_ALUMCALIFICACIONES.constants.Alumno;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.Mensajes;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.SpVarsAlumnos;
import com.ajg.MSO_ALUMCALIFICACIONES.models.request.AlumnoRequest;
import com.ajg.MSO_ALUMCALIFICACIONES.models.response.ResponseAlumno;

@Component
public class AlumnoMapper {

    public Map<String, Object> toSpParams(AlumnoRequest request) {
        return Map.of(
                SpVarsAlumnos.PA_MATRICULA, request.getMatricula(),
                SpVarsAlumnos.PA_NOMBRES, request.getNombres(),
                SpVarsAlumnos.PA_APELLIDOPATERNO, request.getApellidoPaterno(),
                SpVarsAlumnos.PA_APELLIDOMATERNO, request.getApellidoMaterno(),
                SpVarsAlumnos.PA_CURP, request.getCurp(),
                SpVarsAlumnos.PA_GRADO, request.getGrado(),
                SpVarsAlumnos.PA_GRUPO, request.getGrupo()
        );
    }

    public Alumno toDomain(Map<String, Object> db) {
        return new Alumno(
                (String) db.get("MATRICULA"),
                (String) db.get("NOMBRES"),
                (String) db.get("APELLIDOPATERNO"),
                (String) db.get("APELLIDOMATERNO"),
                (String) db.get("CURP"),
                ((Number) db.get("GRADO")).intValue(),
                (String) db.get("GRUPO")
        );
    }

    public ResponseAlumno toResponse(Alumno alumno, boolean esNuevo) {

        String mensaje = esNuevo
                ? Mensajes.EXITO_INSERT
                : Mensajes.EXITO_UPDATE;

        return new ResponseAlumno(200, mensaje, alumno);
    }
}

