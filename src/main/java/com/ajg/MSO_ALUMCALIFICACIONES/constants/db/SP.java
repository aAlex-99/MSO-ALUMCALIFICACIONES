package com.ajg.MSO_ALUMCALIFICACIONES.constants.db;

public class SP {
	
	public static final String SP_UPSERT_ALUMNO = "SP_UPSERT_ALUMNO";
	public static final String SP_GET_BY_MATRICULA = "SP_GET_BY_MATRICULA";
	public static final String SP_GET_ID_BY_NOMBRE = "SP_GET_ID_BY_NOMBRE";
	public static final String SP_UPSERT_CALIFICACION = "SP_UPSERT_CALIFICACION";
	public static final String SP_CALCULAR_PROMEDIO = "SP_CALCULAR_PROMEDIO";
	
	
	public static final String SP_UPDATE = "SP_UPDATE";
	public static final String SP_DELETE = "SP_DELETE";
	
	private SP() {
		throw new IllegalStateException(this.getClass().toString());
	}
}
