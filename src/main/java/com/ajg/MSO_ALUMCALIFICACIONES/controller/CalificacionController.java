package com.ajg.MSO_ALUMCALIFICACIONES.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ajg.MSO_ALUMCALIFICACIONES.constants.Urls;
import com.ajg.MSO_ALUMCALIFICACIONES.models.request.CalificacionesRequest;
import com.ajg.MSO_ALUMCALIFICACIONES.models.response.ResponseCal;
import com.ajg.MSO_ALUMCALIFICACIONES.service.impl.CalificacionServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(Urls.CALIFICACION)
@RequiredArgsConstructor
public class CalificacionController {

    private final CalificacionServiceImpl service;

    @PostMapping
    public ResponseEntity<ResponseCal> procesar(@RequestBody CalificacionesRequest request) {

        ResponseCal response = service.procesar(request);

        return ResponseEntity.ok(response);
    }
}
