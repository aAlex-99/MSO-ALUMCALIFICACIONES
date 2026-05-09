package com.ajg.MSO_ALUMCALIFICACIONES.componets.validator;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.ajg.MSO_ALUMCALIFICACIONES.exception.BadRequestException;
import com.ajg.MSO_ALUMCALIFICACIONES.models.request.AlumnoRequest;
import com.ajg.MSO_ALUMCALIFICACIONES.repository.alumnos.AlumnoRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AlumnoValidator {

    private final AlumnoRepository repository;

    public void validarNoModificables(AlumnoRequest request) {

        Map<String, Object> alumnoDb = repository.obtenerAlumnoPorMatricula(request.getMatricula());

        validarCampo("nombres", request.getNombres(), alumnoDb.get("NOMBRES"));
        validarCampo("apellidoPaterno", request.getApellidoPaterno(), alumnoDb.get("APELLIDOPATERNO"));
        validarCampo("apellidoMaterno", request.getApellidoMaterno(), alumnoDb.get("APELLIDOMATERNO"));
        validarCampo("curp", request.getCurp(), alumnoDb.get("CURP"));
    }

    private void validarCampo(String campo, Object req, Object db) {

        String r = normalizar(req);
        String d = normalizar(db);

        if (r != null && d != null && !r.equals(d)) {
            throw new BadRequestException("El campo " + campo + " no se puede modificar");
        }
    }

    private String normalizar(Object value) {
        if (value == null) return null;

        String texto = value.toString().trim().toUpperCase();
        texto = java.text.Normalizer.normalize(texto, java.text.Normalizer.Form.NFD);
        return texto.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    }
}

