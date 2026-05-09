package com.ajg.MSO_ALUMCALIFICACIONES.service.impl;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.ajg.MSO_ALUMCALIFICACIONES.componets.mapper.AlumnoMapper;
import com.ajg.MSO_ALUMCALIFICACIONES.componets.validator.AlumnoValidator;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.Alumno;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.SpVarsAlumnos;
import com.ajg.MSO_ALUMCALIFICACIONES.models.request.AlumnoRequest;
import com.ajg.MSO_ALUMCALIFICACIONES.models.response.ResponseAlumno;
import com.ajg.MSO_ALUMCALIFICACIONES.repository.alumnos.AlumnoRepository;
import com.ajg.MSO_ALUMCALIFICACIONES.service.IAlumnoService;
import com.ajg.MSO_ALUMCALIFICACIONES.utils.SpValidator;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Data
public class AlumnoServiceImpl implements IAlumnoService {

    private final AlumnoRepository repository;
    private final AlumnoMapper mapper;
    private final AlumnoValidator validator;

    @Override
    public ResponseAlumno procesarAlumno(AlumnoRequest request) {

        log.info(
                "INICIANDO PROCESO ALUMNO MATRICULA={} REQUEST={}",
                request.getMatricula(),
                request
        );

        boolean existe =
                repository.existeAlumno(
                        request.getMatricula()
                );

        if (existe) {
            validator.validarNoModificables(request);
        }

        Map<String, Object> result =
                repository.upsertAlumno(
                        mapper.toSpParams(request)
                );

        SpValidator.validar(
                result,
                SpVarsAlumnos.PA_CODE,
                SpVarsAlumnos.PA_MSG,
                "SP_UPSERT_ALUMNO"
        );

        boolean esNuevo =
                ((Number) result.get(SpVarsAlumnos.PA_ES_NUEVO))
                        .intValue() == 1;

        Map<String, Object> alumnoDb =
                repository.obtenerAlumnoPorMatricula(
                        request.getMatricula()
                );

        Alumno alumno =
                mapper.toDomain(alumnoDb);

        String accion =
                esNuevo
                        ? "INSERTADO"
                        : "ACTUALIZADO";

        log.info(
                "ALUMNO {} CORRECTAMENTE MATRICULA={}",
                accion,
                alumno.getMatricula()
        );

        ResponseAlumno response =
                mapper.toResponse(
                        alumno,
                        esNuevo
                );

        return response;
    }
}