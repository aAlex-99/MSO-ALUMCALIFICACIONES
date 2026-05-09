CREATE OR REPLACE PACKAGE PA_ALUMNOS AS
/**************************************************************************************
   NAME:       PA_ALUMNOS

     Ver        Date          Author                Description
  ---------  ----------     -----------------      -----------------------
    1.0      2026-03-09     Alejandro Jimenez      CRUD alumnos
****************************************************************************************/

PROCEDURE SP_UPSERT_ALUMNO (
    PA_MATRICULA           IN TA_ALUMNOS.MATRICULA%TYPE,
    PA_NOMBRES             IN TA_ALUMNOS.NOMBRES%TYPE,
    PA_APELLIDOPATERNO     IN TA_ALUMNOS.APELLIDOPATERNO%TYPE,
    PA_APELLIDOMATERNO     IN TA_ALUMNOS.APELLIDOMATERNO%TYPE,
    PA_CURP                IN TA_ALUMNOS.CURP%TYPE,
    PA_GRADO               IN TA_ALUMNOS.GRADO%TYPE,
    PA_GRUPO               IN TA_ALUMNOS.GRUPO%TYPE,
    PA_ID_ALUMNO           OUT TA_ALUMNOS.ID_ALUMNO%TYPE,
    PA_ES_NUEVO            OUT NUMBER,
    PA_CODE                OUT NUMBER,
    PA_MSG                 OUT VARCHAR2
);

PROCEDURE SP_GET_BY_MATRICULA (
    PA_MATRICULA   IN TA_ALUMNOS.MATRICULA%TYPE,
    PA_ID_ALUMNO   OUT TA_ALUMNOS.ID_ALUMNO%TYPE,
    PA_CODE        OUT NUMBER,
    PA_MSG         OUT VARCHAR2
);

END PA_ALUMNOS;
/
CREATE OR REPLACE PACKAGE BODY PA_ALUMNOS AS

    VL_UNO  CONSTANT NUMBER := 1;
    VL_CERO CONSTANT NUMBER := 0;

    /*************************************************
      UPSERT ALUMNO
    *************************************************/
    PROCEDURE SP_UPSERT_ALUMNO (
        PA_MATRICULA           IN TA_ALUMNOS.MATRICULA%TYPE,
        PA_NOMBRES             IN TA_ALUMNOS.NOMBRES%TYPE,
        PA_APELLIDOPATERNO     IN TA_ALUMNOS.APELLIDOPATERNO%TYPE,
        PA_APELLIDOMATERNO     IN TA_ALUMNOS.APELLIDOMATERNO%TYPE,
        PA_CURP                IN TA_ALUMNOS.CURP%TYPE,
        PA_GRADO               IN TA_ALUMNOS.GRADO%TYPE,
        PA_GRUPO               IN TA_ALUMNOS.GRUPO%TYPE,
        PA_ID_ALUMNO           OUT TA_ALUMNOS.ID_ALUMNO%TYPE,
        PA_ES_NUEVO            OUT NUMBER,
        PA_CODE                OUT NUMBER,
        PA_MSG                 OUT VARCHAR2
    )
    IS
    BEGIN

        BEGIN
            -- BUSCA EL ALUMNO
            SELECT ID_ALUMNO
            INTO PA_ID_ALUMNO
            FROM TA_ALUMNOS
            WHERE MATRICULA = PA_MATRICULA;

            -- UPDATE
            UPDATE TA_ALUMNOS
            SET GRADO = PA_GRADO,
                GRUPO = PA_GRUPO
            WHERE ID_ALUMNO = PA_ID_ALUMNO;

            PA_ES_NUEVO := VL_CERO;
            PA_CODE := VL_UNO;
            PA_MSG := 'ALUMNO SE ACTUALIZO CORRECTAMENTE';

        EXCEPTION
            WHEN NO_DATA_FOUND THEN

                -- INSERT
                PA_ID_ALUMNO := SEQ_TA_ALUMNOS.NEXTVAL;

                INSERT INTO TA_ALUMNOS (
                    ID_ALUMNO,
                    MATRICULA,
                    NOMBRES,
                    APELLIDOPATERNO,
                    APELLIDOMATERNO,
                    CURP,
                    GRADO,
                    GRUPO,
                    FECHA_REGISTRO
                )
                VALUES (
                    PA_ID_ALUMNO,
                    PA_MATRICULA,
                    PA_NOMBRES,
                    PA_APELLIDOPATERNO,
                    PA_APELLIDOMATERNO,
                    PA_CURP,
                    PA_GRADO,
                    PA_GRUPO,
                    SYSDATE
                );

                PA_ES_NUEVO := VL_UNO;
                PA_CODE := VL_UNO;
                PA_MSG := 'ALUMNO SE INSERTO CORRECTAMENTE';

        END;

    EXCEPTION
    WHEN OTHERS THEN
        PA_CODE := VL_CERO;
        PA_MSG := 'ERROR EN SP_UPSERT_ALUMNO MATRICULA: '
                  || PA_MATRICULA
                  || ' - '
                  || SQLERRM;
    END SP_UPSERT_ALUMNO;


    /*************************************************
      GET BY MATRICULA
    *************************************************/
    PROCEDURE SP_GET_BY_MATRICULA (
        PA_MATRICULA   IN TA_ALUMNOS.MATRICULA%TYPE,
        PA_ID_ALUMNO   OUT TA_ALUMNOS.ID_ALUMNO%TYPE,
        PA_CODE        OUT NUMBER,
        PA_MSG         OUT VARCHAR2
    )
    IS
    BEGIN

        SELECT ID_ALUMNO
        INTO PA_ID_ALUMNO
        FROM TA_ALUMNOS
        WHERE MATRICULA = PA_MATRICULA;

        PA_CODE := VL_UNO;
        PA_MSG := 'ALUMNO CONSULTADO CORRECTAMENTE';

    EXCEPTION
    WHEN NO_DATA_FOUND THEN
        PA_CODE := VL_CERO;
        PA_MSG := 'EL ALUMNO NO EXISTE';

    WHEN OTHERS THEN
        PA_CODE := VL_CERO;
        PA_MSG := 'ERROR EN SP_GET_BY_MATRICULA: ' || SQLERRM;
    END SP_GET_BY_MATRICULA;

END PA_ALUMNOS;
/