package com.consultorio.modelo;

public class Cita {

	private String especialidad;
	private String doctor;
	private String paciente;
	private String fecha;
	private String hora;

	public Cita(String especialidad, String doctor, String paciente, String fecha, String hora) {
		this.especialidad = especialidad;
		this.doctor = doctor;
		this.paciente = paciente;
		this.fecha = fecha;
		this.hora = hora;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public String getDoctor() {
		return doctor;
	}

	public String getPaciente() {
		return paciente;
	}

	public String getFecha() {
		return fecha;
	}

	public String getHora() {
		return hora;
	}

	public String toLinea() {
		return especialidad + ";" + doctor + ";" + paciente + ";" + fecha + ";" + hora;
	}

	public static Cita desdeLinea(String linea) {
		String[] partes = linea.split(";");
		if (partes.length < 5) {
			return null;
		}
		return new Cita(partes[0], partes[1], partes[2], partes[3], partes[4]);
	}
}
