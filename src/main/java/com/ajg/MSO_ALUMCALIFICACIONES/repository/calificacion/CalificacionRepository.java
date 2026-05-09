package com.ajg.MSO_ALUMCALIFICACIONES.repository.calificacion;

import java.sql.Types;
import java.util.Map;

import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.stereotype.Repository;

import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.Paquete;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.SP;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.SpVarsAlumnos;
import com.ajg.MSO_ALUMCALIFICACIONES.constants.db.SpVarsCalificacion;
import com.ajg.MSO_ALUMCALIFICACIONES.exception.BadRequestException;
import com.ajg.MSO_ALUMCALIFICACIONES.utils.JdbcUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@RequiredArgsConstructor
@Slf4j
public class CalificacionRepository {

    private final JdbcUtils jdbcUtils;

    public Integer getIdAlumno(String matricula) {
        Map<String, Object> result =
                jdbcUtils.execute(
                        Paquete.PA_ALUMNOS,
                        SP.SP_GET_BY_MATRICULA,
                        Map.of(
                                SpVarsAlumnos.PA_MATRICULA,
                                matricula
                        ),
                        new SqlParameter(SpVarsAlumnos.PA_MATRICULA,Types.VARCHAR),
                        new SqlOutParameter(SpVarsAlumnos.PA_ID_ALUMNO,Types.INTEGER),
                        new SqlOutParameter(SpVarsAlumnos.PA_CODE,Types.INTEGER),
                        new SqlOutParameter(SpVarsAlumnos.PA_MSG,Types.VARCHAR)
                );

        Integer code =
                ((Number) result.get(SpVarsAlumnos.PA_CODE))
                        .intValue();

        if (code != 1) {
            log.error(
                    "Error getIdAlumno -> {}",
                    result.get(SpVarsAlumnos.PA_MSG)
            );
            return null;
        }
        return ((Number)
                result.get(SpVarsAlumnos.PA_ID_ALUMNO))
                .intValue();
    }
    public Integer getIdMateria(String nombre) {

        Map<String, Object> result =
                jdbcUtils.execute(
                        Paquete.PA_MATERIAS,
                        SP.SP_GET_ID_BY_NOMBRE,
                        Map.of(
                                SpVarsCalificacion.PA_NOMBRES,nombre
                        ),
                        new SqlParameter(SpVarsCalificacion.PA_NOMBRES,Types.VARCHAR),
                        new SqlOutParameter(SpVarsCalificacion.PA_ID,Types.INTEGER),
                        new SqlOutParameter(SpVarsCalificacion.PA_CODE,Types.INTEGER),
                        new SqlOutParameter(SpVarsCalificacion.PA_MSG,Types.VARCHAR)
                );

        Integer code =
                ((Number) result.get(SpVarsCalificacion.PA_CODE))
                        .intValue();
        if (code != 1) {

            String msg =
                    String.valueOf(
                            result.get(SpVarsCalificacion.PA_MSG)
                    );

            log.error("Error getIdMateria -> {}", msg);

            throw new BadRequestException(msg);
        }

        return ((Number)
                result.get(SpVarsCalificacion.PA_ID))
                .intValue();
    }

    public boolean upsertCalificacion(
            Integer idAlumno,
            Integer idMateria,
            Double calificacion
    ) {

        Map<String, Object> result =
                jdbcUtils.execute(
                        Paquete.PA_CALIFICACION,
                        SP.SP_UPSERT_CALIFICACION,
                        Map.of(SpVarsCalificacion.PA_ID_ALUMNO,idAlumno,
                               SpVarsCalificacion.PA_ID_MATERIA,idMateria,
                                SpVarsCalificacion.PA_CALIFICACION,calificacion
                        ),
                        new SqlParameter(SpVarsCalificacion.PA_ID_ALUMNO,Types.INTEGER),
                        new SqlParameter(SpVarsCalificacion.PA_ID_MATERIA,Types.INTEGER),
                        new SqlParameter(SpVarsCalificacion.PA_CALIFICACION,Types.DOUBLE),
                        new SqlOutParameter(SpVarsAlumnos.PA_ES_NUEVO,Types.INTEGER),
                        new SqlOutParameter(SpVarsCalificacion.PA_CODE,Types.INTEGER),
                        new SqlOutParameter(SpVarsCalificacion.PA_MSG,Types.VARCHAR)
                );

        Integer code =
                ((Number) result.get(SpVarsCalificacion.PA_CODE))
                        .intValue();
        if (code != 1) {
            String msg =
                    String.valueOf(
                            result.get(SpVarsCalificacion.PA_MSG)
                    );
            log.error("Error upsertCalificacion -> {}", msg);

            throw new BadRequestException(msg);
        }
        Integer esNuevo =
                ((Number) result.get(SpVarsAlumnos.PA_ES_NUEVO))
                        .intValue();

        return esNuevo == 1;
    }
    
    public Double calcularPromedio(Integer idAlumno) {
        Map<String, Object> result =
                jdbcUtils.execute(
                        Paquete.PA_CALIFICACION,SP.SP_CALCULAR_PROMEDIO,
                        Map.of(SpVarsCalificacion.PA_ID_ALUMNO,idAlumno),
                        new SqlParameter(SpVarsCalificacion.PA_ID_ALUMNO,Types.INTEGER),
                        new SqlOutParameter(SpVarsCalificacion.PA_PROMEDIO,Types.DOUBLE),
                        new SqlOutParameter(SpVarsCalificacion.PA_CODE,Types.INTEGER),
                        new SqlOutParameter( SpVarsCalificacion.PA_MSG,Types.VARCHAR
                        )
                );

        Integer code =
                ((Number) result.get(SpVarsCalificacion.PA_CODE))
                        .intValue();
        if (code != 1) {
            String msg =
                    String.valueOf(
                            result.get(SpVarsCalificacion.PA_MSG)
                    );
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