package com.consultorio.modelo;

public class Doctor extends Consultorio {

	private String especialidad;

	public Doctor(String nombre, String especialidad) {
		super(nombre);
		this.especialidad = especialidad;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	@Override
	public String toString() {
		return nombre + " (" + especialidad + ")";
	}
}
