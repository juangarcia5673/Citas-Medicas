package com.consultorio.modelo;

public class Paciente extends Consultorio {

	private int edad;
	private String sexo;
	private String sintoma;

	public Paciente(String nombre, int edad, String sexo, String sintoma) {
		super(nombre);
		this.edad = edad;
		this.sexo = sexo;
		this.sintoma = sintoma;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getSintoma() {
		return sintoma;
	}

	public void setSintoma(String sintoma) {
		this.sintoma = sintoma;
	}
}
