package com.ajg.MSO_ALUMCALIFICACIONES.service;

import com.ajg.MSO_ALUMCALIFICACIONES.models.request.CalificacionesRequest;
import com.ajg.MSO_ALUMCALIFICACIONES.models.response.ResponseCal;

public interface ICalificacionService {

    ResponseCal procesar(CalificacionesRequest request);
}

