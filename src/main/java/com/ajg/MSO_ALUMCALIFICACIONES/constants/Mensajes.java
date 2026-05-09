package com.ajg.MSO_ALUMCALIFICACIONES.constants;

public class Mensajes {
	
	public static final String EXITO_INSERT = "Alumno insertado correctamente";
	public static final String EXITO_UPDATE = "Alumno actualizado correctamente";
	
	public static final String EXITO_INSERT_MATERIA = "Materias insertadas correctamente";
	public static final String EXITO_UPDATE_MATERIA = "Materias actualizadas correctamente";
	
	public static final String ALUMNO_NO_EXITE  = "El alumno no existe";
	private Mensajes() {
		throw new IllegalStateException(this.getClass().toString());
	}

}
