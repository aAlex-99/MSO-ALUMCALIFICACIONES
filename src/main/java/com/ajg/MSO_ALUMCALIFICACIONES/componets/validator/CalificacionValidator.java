package com.ajg.MSO_ALUMCALIFICACIONES.componets.validator;

import org.springframework.stereotype.Component;

import com.ajg.MSO_ALUMCALIFICACIONES.exception.BadRequestException;
import com.ajg.MSO_ALUMCALIFICACIONES.models.request.MateriaCal;

@Component
public class CalificacionValidator {

    public void validar(MateriaCal m) {

        validarCampo("espanol", m.getEspanol());
        validarCampo("matematicas", m.getMatematicas());
        validarCampo("historia", m.getHistoria());
        validarCampo("ingles", m.getIngles());
    }

    private void validarCampo(String materia, Double calificacion) {

        if (calificacion == null) {
            throw new BadRequestException("La calificación de " + materia + " es obligatoria");
        }

        if (calificacion < 0 || calificacion > 10) {
            throw new BadRequestException("La calificación de " + materia + " debe estar entre 0 y 10");
        }
    }
}

