CREATE OR REPLACE PACKAGE PA_MATERIAS AS
/**************************************************************************************
   NAME:       PA_MATERIAS

     Ver        Date          Author                Description
  ---------  ----------     -----------------      -----------------------
    1.0      2026-03-09     Alejandro Jimenez      CONSULTAS DE MATERIAS
****************************************************************************************/

PROCEDURE SP_GET_ID_BY_NOMBRE (
    PA_NOMBRE  IN VARCHAR2,
    PA_ID      OUT NUMBER,
    PA_CODE    OUT NUMBER,
    PA_MSG     OUT VARCHAR2
);

END PA_MATERIAS;
/

CREATE OR REPLACE PACKAGE BODY PA_MATERIAS AS

    VL_UNO  CONSTANT NUMBER := 1;
    VL_CERO CONSTANT NUMBER := 0;

    /*************************************************
      OBTENER ID DE MATERIA POR NOMBRE
    *************************************************/
    PROCEDURE SP_GET_ID_BY_NOMBRE (
        PA_NOMBRE  IN VARCHAR2,
        PA_ID      OUT NUMBER,
        PA_CODE    OUT NUMBER,
        PA_MSG     OUT VARCHAR2
    )
    IS
    BEGIN

        SELECT ID_MATERIA
        INTO PA_ID
        FROM TA_MATERIAS
        WHERE UPPER(TRIM(NOMBRE_MATERIA)) = UPPER(TRIM(PA_NOMBRE));

        PA_CODE := VL_UNO;
        PA_MSG := 'MATERIA CONSULTADA CORRECTAMENTE';

EXCEPTION

    WHEN NO_DATA_FOUND THEN
        PA_ID := NULL;
        PA_CODE := VL_CERO;
        PA_MSG := 'LA MATERIA NO EXISTE';

    WHEN TOO_MANY_ROWS THEN
        PA_ID := NULL;
        PA_CODE := VL_CERO;
        PA_MSG := 'EXISTEN MULTIPLES MATERIAS CON EL MISMO NOMBRE';

    WHEN OTHERS THEN
        PA_ID := NULL;
        PA_CODE := VL_CERO;
        PA_MSG := 'ERROR EN SP_GET_ID_BY_NOMBRE: ' || SQLERRM;

    END SP_GET_ID_BY_NOMBRE;

END PA_MATERIAS;
/