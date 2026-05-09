package com.ajg.MSO_ALUMCALIFICACIONES.models.response;

import com.ajg.MSO_ALUMCALIFICACIONES.models.request.MateriaCal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseCal {

    private int status;
    private String mensaje;
    private String matricula;
    private MateriaCal calificaciones;
    private Double promedio;

}
