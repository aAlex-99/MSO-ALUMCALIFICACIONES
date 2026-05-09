package com.ajg.MSO_ALUMCALIFICACIONES.repository.alumnos;
import java.sql.Types;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.stereotype.Repository;

import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.Paquete;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.SP;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.SpVarsAlumnos;
import com.ajg.MSO_ALUMCALIFICACIONES.exception.BadRequestException;
import com.ajg.MSO_ALUMCALIFICACIONES.utils.JdbcUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@RequiredArgsConstructor
@Slf4j
public class AlumnoRepository {

    private final JdbcUtils jdbcUtils;
    private final JdbcTemplate jdbcTemplate;

    public Map<String, Object> upsertAlumno(
            Map<String, Object> params
    ) {

        Map<String, Object> result =
                jdbcUtils.execute(
                        Paquete.PA_ALUMNOS,SP.SP_UPSERT_ALUMNO,params,
                        new SqlParameter(SpVarsAlumnos.PA_MATRICULA,Types.VARCHAR),
                        new SqlParameter(SpVarsAlumnos.PA_NOMBRES,Types.VARCHAR),
                        new SqlParameter(SpVarsAlumnos.PA_APELLIDOPATERNO,Types.VARCHAR),
                        new SqlParameter(SpVarsAlumnos.PA_APELLIDOMATERNO,Types.VARCHAR),
                        new SqlParameter(SpVarsAlumnos.PA_CURP,Types.VARCHAR),
                        new SqlParameter(SpVarsAlumnos.PA_GRADO,Types.INTEGER),
                        new SqlParameter(SpVarsAlumnos.PA_GRUPO,Types.VARCHAR),
                        new SqlOutParameter(SpVarsAlumnos.PA_ID_ALUMNO,Types.INTEGER),
                        new SqlOutParameter(SpVarsAlumnos.PA_ES_NUEVO,Types.INTEGER),
                        new SqlOutParameter(SpVarsAlumnos.PA_CODE,Types.INTEGER),
                        new SqlOutParameter(SpVarsAlumnos.PA_MSG,Types.VARCHAR)
                );

        Integer code =
                ((Number) result.get(SpVarsAlumnos.PA_CODE)).intValue();
        if (code != 1) {
            String msg =
                    String.valueOf(result.get(SpVarsAlumnos.PA_MSG));
            log.error(
                    "Error upsertAlumno -> {}",msg);
            throw new BadRequestException(msg);
        }
        return result;
    }

    public Map<String, Object> obtenerAlumnoPorMatricula(
            String matricula
    ) {

        String sql =
                "SELECT MATRICULA, NOMBRES, " +
                "APELLIDOPATERNO, APELLIDOMATERNO, " +
                "CURP, GRADO, GRUPO " +
                "FROM TA_ALUMNOS " +
                "WHERE MATRICULA = ?";

        return jdbcTemplate.queryForMap(
                sql,
                matricula
        );
    }

    public boolean existeAlumno(String matricula) {

        String sql =
                "SELECT COUNT(*) " +
                "FROM TA_ALUMNOS " +
                "WHERE MATRICULA = ?";

        Integer count =
                jdbcTemplate.queryForObject(
                        sql,
                        Integer.class,
                        matricula
                );
        return count != null && count > 0;
    }

    public Integer getIdAlumno(String matricula) {

        Map<String, Object> result =
                jdbcUtils.execute(Paquete.PA_ALUMNOS,SP.SP_GET_BY_MATRICULA,
                        Map.of(SpVarsAlumnos.PA_MATRICULA,matricula),
                        new SqlParameter(SpVarsAlumnos.PA_MATRICULA,Types.VARCHAR),
                        new SqlOutParameter(SpVarsAlumnos.PA_ID_ALUMNO,Types.INTEGER),
                        new SqlOutParameter(SpVarsAlumnos.PA_CODE,Types.INTEGER),
                        new SqlOutParameter(SpVarsAlumnos.PA_MSG,Types.VARCHAR));
        Integer code =
                ((Number) result.get(SpVarsAlumnos.PA_CODE)).intValue();
        if (code != 1) {

            String msg =
                    String.valueOf(result.get(SpVarsAlumnos.PA_MSG));

            log.error(
                    "Error getIdAlumno -> {}",
                    msg
            );

            return null;
        }

        return ((Number)
                result.get(SpVarsAlumnos.PA_ID_ALUMNO)).intValue();
    }
}