package com.consultorio.modelo;

/**
 * Superclase del sistema. Tanto el Doctor como el Paciente heredan de esta
 * clase, ya que ambos son personas que participan dentro del consultorio.
 */
public abstract class Consultorio {

	protected String nombre;

	public Consultorio(String nombre) {
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
