package com.ajg.MSO_ALUMCALIFICACIONES.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ajg.MSO_ALUMCALIFICACIONES.constants.Urls;
import com.ajg.MSO_ALUMCALIFICACIONES.models.request.AlumnoRequest;
import com.ajg.MSO_ALUMCALIFICACIONES.models.response.ResponseAlumno;
import com.ajg.MSO_ALUMCALIFICACIONES.service.impl.AlumnoServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(Urls.ALUMNOS_API)
@RequiredArgsConstructor
public class AlumnoController {

    private final AlumnoServiceImpl service;

    @PostMapping
    public ResponseEntity<ResponseAlumno> procesar(@RequestBody AlumnoRequest request) {
        return ResponseEntity.ok(service.procesarAlumno(request));
    }
}
