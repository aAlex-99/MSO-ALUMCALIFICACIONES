package com.ajg.MSO_ALUMCALIFICACIONES.exception;

import java.time.LocalDateTime;

import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ajg.MSO_ALUMCALIFICACIONES.constants.Numeros;
import com.ajg.MSO_ALUMCALIFICACIONES.models.response.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 400 - VALIDACIONES
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(
            BadRequestException ex,
            HttpServletRequest request
    ) {

        log.warn(
                "BAD_REQUEST path={} message={}",
                request.getRequestURI(),
                ex.getMessage()
        );

        return ResponseEntity.badRequest().body(
                ErrorResponse.builder()
                        .code(Numeros.P400)
                        .message(ex.getMessage())
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    // 404
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            NotFoundException ex,
            HttpServletRequest request
    ) {

        log.warn(
                "NOT_FOUND path={} message={}",
                request.getRequestURI(),
                ex.getMessage()
        );

        return ResponseEntity.status(Numeros.P404).body(
                ErrorResponse.builder()
                        .code(Numeros.P404)
                        .message(ex.getMessage())
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    // ERRORES DB
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ErrorResponse> handleDatabase(
            DataAccessException ex,
            HttpServletRequest request
    ) {

        log.error(
                "ERROR DE DBA path={} message={}",
                request.getRequestURI(),
                ex.getMessage(),
                ex
        );

        return ResponseEntity.status(Numeros.P500).body(
                ErrorResponse.builder()
                        .code(Numeros.P500)
                        .message("Error en base de datos")
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    //ERROR GENERAL
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(
            Exception ex,
            HttpServletRequest request
    ) {

        log.error(
                "ERROR INTERNO path={} message={}",
                request.getRequestURI(),
                ex.getMessage(),
                ex
        );

        return ResponseEntity.status(Numeros.P500).body(
                ErrorResponse.builder()
                        .code(Numeros.P500)
                        .message("Error interno del servidor")
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }
}