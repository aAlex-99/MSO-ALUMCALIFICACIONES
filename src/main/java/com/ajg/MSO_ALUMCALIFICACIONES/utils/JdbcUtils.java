package com.ajg.MSO_ALUMCALIFICACIONES.utils;

import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JdbcUtils {

    private final JdbcTemplate jdbcTemplate;

    public Map<String, Object> execute(
            String paquete,
            String sp,
            Map<String, Object> inParams,
            SqlParameter... params
    ) {

        SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate)
                .withCatalogName(paquete)
                .withProcedureName(sp)
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(params);

        return call.execute(inParams);
    }
}

