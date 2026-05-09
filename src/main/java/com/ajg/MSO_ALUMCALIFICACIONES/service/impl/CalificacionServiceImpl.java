package com.ajg.MSO_ALUMCALIFICACIONES.service.impl;

import org.springframework.stereotype.Service;

import com.ajg.MSO_ALUMCALIFICACIONES.componets.mapper.CalificacionMapper;
import com.ajg.MSO_ALUMCALIFICACIONES.componets.validator.CalificacionValidator;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.Materias;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.Mensajes;
import com.ajg.MSO_ALUMCALIFICACIONES.exception.BadRequestException;
import com.ajg.MSO_ALUMCALIFICACIONES.models.request.CalificacionesRequest;
import com.ajg.MSO_ALUMCALIFICACIONES.models.request.MateriaCal;
import com.ajg.MSO_ALUMCALIFICACIONES.models.response.ResponseCal;
import com.ajg.MSO_ALUMCALIFICACIONES.repository.alumnos.AlumnoRepository;
import com.ajg.MSO_ALUMCALIFICACIONES.repository.calificacion.CalificacionRepository;
import com.ajg.MSO_ALUMCALIFICACIONES.repository.calificacion.MateriaRepository;
import com.ajg.MSO_ALUMCALIFICACIONES.repository.calificacion.PromedioRepository;
import com.ajg.MSO_ALUMCALIFICACIONES.service.ICalificacionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CalificacionServiceImpl
        implements ICalificacionService {

    private final AlumnoRepository alumnoRepository;
    private final MateriaRepository materiaRepository;
    private final CalificacionRepository calificacionRepository;
    private final PromedioRepository promedioRepository;

    private final CalificacionValidator validator;
    private final CalificacionMapper mapper;

    @Override
    public ResponseCal procesar(
            CalificacionesRequest request
    ) {

        log.info(
                "INICIANDO PROCESO CALIFICACIONES MATRICULA={} REQUEST={}",
                request.getMatricula(),
                request
        );

        boolean existe =
                alumnoRepository.existeAlumno(
                        request.getMatricula()
                );

        if (!existe) {

            log.error(
                    "EL ALUMNO NO EXISTE MATRICULA={}",
                    request.getMatricula()
            );

            throw new BadRequestException(
                    Mensajes.ALUMNO_NO_EXITE
            );
        }

        Integer idAlumno =
                alumnoRepository.getIdAlumno(
                        request.getMatricula()
                );

        validator.validar(
                request.getMateriaCal()
        );

        boolean esNuevo =
                procesarMaterias(
                        idAlumno,
                        request.getMateriaCal()
                );

        Double promedio =
                promedioRepository.calcularPromedio(
                        idAlumno
                );

        ResponseCal response =
                mapper.toResponse(
                        request.getMatricula(),
                        request.getMateriaCal(),
                        promedio,
                        esNuevo
                );

        log.info(
                "CALIFICACIONES {} CORRECTAMENTE MATRICULA={}",
                esNuevo
                        ? "INSERTADAS"
                        : "ACTUALIZADAS",
                request.getMatricula()
        );

        log.info(
                "RESPONSE={}",
                response
        );

        return response;
    }

    private boolean procesarMaterias(
            Integer idAlumno,
            MateriaCal m
    ) {

        boolean esNuevo = false;

        esNuevo |= procesar(
                idAlumno,
                Materias.ESPANOL,
                m.getEspanol()
        );

        esNuevo |= procesar(
                idAlumno,
                Materias.MATEMATICAS,
                m.getMatematicas()
        );

        esNuevo |= procesar(
                idAlumno,
                Materias.HISTORIA,
                m.getHistoria()
        );

        esNuevo |= procesar(
                idAlumno,
                Materias.INGLES,
                m.getIngles()
        );

        return esNuevo;
    }

    private boolean procesar(
            Integer idAlumno,
            String materia,
            Double calificacion
    ) {

        Integer idMateria =
                materiaRepository.getIdMateria(
                        materia
                );

        return calificacionRepository.upsertCalificacion(
                idAlumno,
                idMateria,
                calificacion
        );
    }
}