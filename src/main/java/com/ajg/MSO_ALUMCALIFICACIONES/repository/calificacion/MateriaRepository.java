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
public class MateriaRepository {

    private final JdbcUtils jdbcUtils;

    public Integer getIdMateria(String nombre) {

        Map<String, Object> result =
                jdbcUtils.execute(
                        Paquete.PA_MATERIAS,
                        SP.SP_GET_ID_BY_NOMBRE,
                        Map.of(SpVarsCalificacion.PA_NOMBRES,nombre),
                        new SqlParameter(SpVarsCalificacion.PA_NOMBRES,Types.VARCHAR),
                        new SqlOutParameter(SpVarsCalificacion.PA_ID,Types.INTEGER),
                        new SqlOutParameter(SpVarsCalificacion.PA_CODE,Types.INTEGER),
                        new SqlOutParameter(SpVarsCalificacion.PA_MSG,Types.VARCHAR)
                );

        Integer code =
                ((Number) result.get(SpVarsCalificacion.PA_CODE)).intValue();

        if (code != 1) {

            String msg =
                    String.valueOf(result.get(SpVarsCalificacion.PA_MSG));

            log.error(
                    "Error getIdMateria -> {}",
                    msg
            );

            throw new BadRequestException(msg);
        }

        return ((Number)
                result.get(
                        SpVarsCalificacion.PA_ID
                )).intValue();
    }
}