package com.ajg.MSO_ALUMCALIFICACIONES.models.response;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ErrorResponse {

    private Integer code;
    private String message;
    private String path;
    private LocalDateTime timestamp;
}