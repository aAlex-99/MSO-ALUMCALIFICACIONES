package com.ajg.MSO_ALUMCALIFICACIONES.utils;

import java.util.Map;

import com.ajg.MSO_ALUMCALIFICACIONES.exception.BadRequestException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SpValidator {

    private SpValidator() {
    }

    public static void validar(
            Map<String, Object> result,
            String codeKey,
            String msgKey,
            String contexto
    ) {

        Integer code =
                ((Number) result.get(codeKey)).intValue();

        String msg =
                String.valueOf(result.get(msgKey));

        if (code != 1) {

            log.error(
                    "SP_ERROR contexto={} message={}",
                    contexto,
                    msg
            );

            throw new BadRequestException(msg);
        }
    }
}