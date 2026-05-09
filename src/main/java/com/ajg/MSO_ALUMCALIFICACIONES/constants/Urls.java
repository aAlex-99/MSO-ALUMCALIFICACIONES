package com.ajg.MSO_ALUMCALIFICACIONES.constants;

public class Urls {
	
	public static final String ALUMNOS_API = "/api/alumnos";
	public static final String CALIFICACION = ALUMNOS_API + "/calificacion";
	
	private Urls() {
		throw new IllegalStateException(this.getClass().toString());
	}

}
