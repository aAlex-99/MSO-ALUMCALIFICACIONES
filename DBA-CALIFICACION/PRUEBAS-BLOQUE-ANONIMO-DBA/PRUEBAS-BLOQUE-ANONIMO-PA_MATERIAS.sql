    /*************************************************
      OBTENER ID DE MATERIA POR NOMBRE
    *************************************************/
SET SERVEROUTPUT ON;
DECLARE
  PA_NOMBRE VARCHAR2(200);
  PA_ID NUMBER;
  PA_CODE NUMBER;
  PA_MSG VARCHAR2(200);
BEGIN
  PA_NOMBRE := 'INGLES';

  PA_MATERIAS.SP_GET_ID_BY_NOMBRE(
    PA_NOMBRE => PA_NOMBRE,
    PA_ID => PA_ID,
    PA_CODE => PA_CODE,
    PA_MSG => PA_MSG
  );

DBMS_OUTPUT.PUT_LINE('PA_ID = ' || PA_ID);
 
DBMS_OUTPUT.PUT_LINE('PA_CODE = ' || PA_CODE);

DBMS_OUTPUT.PUT_LINE('PA_MSG = ' || PA_MSG);

END;

