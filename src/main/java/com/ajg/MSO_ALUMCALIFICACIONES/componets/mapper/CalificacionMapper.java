package com.ajg.MSO_ALUMCALIFICACIONES.componets.mapper;

import org.springframework.stereotype.Component;

import com.ajg.MSO_ALUMCALIFICACIONES.constants.Mensajes;
import com.ajg.MSO_ALUMCALIFICACIONES.models.request.MateriaCal;
import com.ajg.MSO_ALUMCALIFICACIONES.models.response.ResponseCal;

@Component
public class CalificacionMapper {

    public ResponseCal toResponse(
            String matricula,
            MateriaCal materias,
            Double promedio,
            boolean esNuevo
    ) {

        String mensaje = esNuevo
                ? Mensajes.EXITO_INSERT_MATERIA
                : Mensajes.EXITO_UPDATE_MATERIA;

        return new ResponseCal(
                200,
                mensaje,
                matricula,
                materias,
                promedio
        );
    }
}

