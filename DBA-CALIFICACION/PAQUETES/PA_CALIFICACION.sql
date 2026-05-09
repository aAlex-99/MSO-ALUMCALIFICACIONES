CREATE OR REPLACE PACKAGE PA_CALIFICACION AS
/**************************************************************************************
   NAME:       PA_CALIFICACION

     Ver        Date          Author                Description
  ---------  ----------     -----------------      -----------------------
    1.0      2026-03-09     Alejandro Jimenez      GESTION DE CALIFICACIONES
****************************************************************************************/

PROCEDURE SP_UPSERT_CALIFICACION (
    PA_ID_ALUMNO     IN NUMBER,
    PA_ID_MATERIA    IN NUMBER,
    PA_CALIFICACION  IN NUMBER,
    PA_ES_NUEVO      OUT NUMBER,
    PA_CODE          OUT NUMBER,
    PA_MSG           OUT VARCHAR2
);

PROCEDURE SP_CALCULAR_PROMEDIO (
    PA_ID_ALUMNO     IN NUMBER,
    PA_PROMEDIO      OUT NUMBER,
    PA_CODE          OUT NUMBER,
    PA_MSG           OUT VARCHAR2
);

END PA_CALIFICACION;
/

CREATE OR REPLACE PACKAGE BODY PA_CALIFICACION AS

    VL_UNO  CONSTANT NUMBER := 1;
    VL_CERO CONSTANT NUMBER := 0;

    /*************************************************
      UPSERT CALIFICACION
    *************************************************/
    PROCEDURE SP_UPSERT_CALIFICACION (
        PA_ID_ALUMNO     IN NUMBER,
        PA_ID_MATERIA    IN NUMBER,
        PA_CALIFICACION  IN NUMBER,
        PA_ES_NUEVO      OUT NUMBER,
        PA_CODE          OUT NUMBER,
        PA_MSG           OUT VARCHAR2
    )
    IS
        VL_EXISTE NUMBER;
    BEGIN

        -- VALIDAR RANGO DE CALIFICACION
        IF PA_CALIFICACION < 0 OR PA_CALIFICACION > 10 THEN
            PA_ES_NUEVO := NULL;
            PA_CODE := VL_CERO;
            PA_MSG := 'LA CALIFICACION DEBE ESTAR ENTRE 0 Y 10';
            RETURN;
        END IF;

        SELECT COUNT(1)
        INTO VL_EXISTE
        FROM TA_CALIFICACIONES
        WHERE ID_ALUMNO = PA_ID_ALUMNO
          AND ID_MATERIA = PA_ID_MATERIA;

        IF VL_EXISTE > VL_CERO THEN

            -- UPDATE
            UPDATE TA_CALIFICACIONES
            SET CALIFICACION = PA_CALIFICACION
            WHERE ID_ALUMNO = PA_ID_ALUMNO
              AND ID_MATERIA = PA_ID_MATERIA;

            PA_ES_NUEVO := VL_CERO;
            PA_CODE := VL_UNO;
            PA_MSG := 'CALIFICACION ACTUALIZADA CORRECTAMENTE';

        ELSE

            -- INSERT
            INSERT INTO TA_CALIFICACIONES (
                ID_CALIFICACION,
                ID_ALUMNO,
                ID_MATERIA,
                CALIFICACION
            )
            VALUES (
                SEQ_TA_CALIFICACIONES.NEXTVAL,
                PA_ID_ALUMNO,
                PA_ID_MATERIA,
                PA_CALIFICACION
            );

            PA_ES_NUEVO := VL_UNO;
            PA_CODE := VL_UNO;
            PA_MSG := 'CALIFICACION INSERTADA CORRECTAMENTE';

        END IF;

        EXCEPTION
            WHEN OTHERS THEN
                PA_ES_NUEVO := NULL;
                PA_CODE := VL_CERO;
                PA_MSG := 'ERROR EN SP_UPSERT_CALIFICACION '
                        || 'ALUMNO=' || PA_ID_ALUMNO
                        || ' MATERIA=' || PA_ID_MATERIA
                        || ' - '
                        || SQLERRM;
        END SP_UPSERT_CALIFICACION;


    /*************************************************
      CALCULAR PROMEDIO
    *************************************************/
    PROCEDURE SP_CALCULAR_PROMEDIO (
        PA_ID_ALUMNO     IN NUMBER,
        PA_PROMEDIO      OUT NUMBER,
        PA_CODE          OUT NUMBER,
        PA_MSG           OUT VARCHAR2
    )
    IS
        VL_EXISTE NUMBER;
    BEGIN

        -- VALIDAR EXISTENCIA DEL ALUMNO
        SELECT COUNT(1)
        INTO VL_EXISTE
        FROM TA_ALUMNOS
        WHERE ID_ALUMNO = PA_ID_ALUMNO;

        IF VL_EXISTE = VL_CERO THEN
            PA_PROMEDIO := NULL;
            PA_CODE := VL_CERO;
            PA_MSG := 'EL ALUMNO NO EXISTE';
            RETURN;
        END IF;

        -- CALCULAR PROMEDIO
        SELECT ROUND(NVL(AVG(CALIFICACION), 0), 2)
        INTO PA_PROMEDIO
        FROM TA_CALIFICACIONES
        WHERE ID_ALUMNO = PA_ID_ALUMNO;

        -- ACTUALIZAR PROMEDIO
        UPDATE TA_ALUMNOS
        SET PROMEDIO = PA_PROMEDIO
        WHERE ID_ALUMNO = PA_ID_ALUMNO;

        PA_CODE := VL_UNO;
        PA_MSG := 'PROMEDIO CALCULADO CORRECTAMENTE';

    EXCEPTION
    WHEN OTHERS THEN
        PA_PROMEDIO := NULL;
        PA_CODE := VL_CERO;
        PA_MSG := 'ERROR EN SP_CALCULAR_PROMEDIO '
                  || 'ALUMNO=' || PA_ID_ALUMNO
                  || ' - '
                  || SQLERRM;
    END SP_CALCULAR_PROMEDIO;

END PA_CALIFICACION;
/