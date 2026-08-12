package com.consultorio.dao;

import com.consultorio.modelo.Doctor;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/**
 * Lee la lista de doctores desde el archivo data/doctores.txt. Cada línea tiene
 * el formato: especialidad;nombreDoctor
 */
public class DoctorDAOArchivo implements DoctorDAO {

	private final String rutaArchivo;

	public DoctorDAOArchivo(String rutaArchivo) {
		this.rutaArchivo = rutaArchivo;
	}

	@Override
	public List<Doctor> obtenerTodos() {
		List<Doctor> doctores = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(
				new InputStreamReader(new FileInputStream(rutaArchivo), StandardCharsets.UTF_8))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				linea = linea.trim();
				if (linea.isEmpty()) {
					continue;
				}
				String[] partes = linea.split(";");
				if (partes.length == 2) {
					doctores.add(new Doctor(partes[1].trim(), partes[0].trim()));
				}
			}
		} catch (IOException e) {
			System.err.println("No se pudo leer el archivo de doctores: " + e.getMessage());
		}
		return doctores;
	}

	@Override
	public List<Doctor> obtenerPorEspecialidad(String especialidad) {
		List<Doctor> resultado = new ArrayList<>();
		for (Doctor d : obtenerTodos()) {
			if (d.getEspecialidad().equalsIgnoreCase(especialidad)) {
				resultado.add(d);
			}
		}
		return resultado;
	}

	@Override
	public List<String> obtenerEspecialidades() {
		LinkedHashSet<String> especialidades = new LinkedHashSet<>();
		for (Doctor d : obtenerTodos()) {
			especialidades.add(d.getEspecialidad());
		}
		return new ArrayList<>(especialidades);
	}
}
