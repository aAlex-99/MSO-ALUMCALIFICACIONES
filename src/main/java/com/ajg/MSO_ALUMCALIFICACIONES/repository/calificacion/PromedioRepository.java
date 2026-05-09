package com.ajg.MSO_ALUMCALIFICACIONES.repository.calificacion;

import java.sql.Types;
import java.util.Map;

import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.stereotype.Repository;

import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.Paquete;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.SP;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.SpVarsCalificacion;
import com.ajg.MSO_ALUMCALIFICACIONES.exception.BadRequestException;
import com.ajg.MSO_ALUMCALIFICACIONES.utils.JdbcUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@RequiredArgsConstructor
@Slf4j
public class PromedioRepository {

    private final JdbcUtils jdbcUtils;

    public Double calcularPromedio(Integer idAlumno) {

        Map<String, Object> result =
                jdbcUtils.execute(
                        Paquete.PA_CALIFICACION, SP.SP_CALCULAR_PROMEDIO,
                        Map.of(SpVarsCalificacion.PA_ID_ALUMNO,idAlumno),
                        new SqlParameter(SpVarsCalificacion.PA_ID_ALUMNO,Types.INTEGER),
                        new SqlOutParameter(SpVarsCalificacion.PA_PROMEDIO,Types.DOUBLE),
                        new SqlOutParameter(SpVarsCalificacion.PA_CODE,Types.INTEGER),
                        new SqlOutParameter(SpVarsCalificacion.PA_MSG,Types.VARCHAR)
                );

        Integer code =
                ((Number) result.get(SpVarsCalificacion.PA_CODE)).intValue();

        if (code != 1) {
            String msg =
                    String.valueOf(result.get(SpVarsCalificacion.PA_MSG));

            log.error(
                    "Error calcularPromedio alumno={} -> {}",
                    idAlumno,
                    msg
            );

            throw new BadRequestException(msg);
        }

        Object promedio =
                result.get(SpVarsCalificacion.PA_PROMEDIO);

        return promedio != null
                ? ((Number) promedio).doubleValue()
                : 0.0;
    }
}