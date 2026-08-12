package com.consultorio.dao;

import com.consultorio.modelo.Cita;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Guarda y consulta las citas en data/citas.txt. El archivo se abre siempre en
 * modo "append" para que las citas ya registradas no se pierdan ni se
 * sobrescriban.
 */
public class CitaDAOArchivo implements CitaDAO {

	private final String rutaArchivo;

	public CitaDAOArchivo(String rutaArchivo) {
		this.rutaArchivo = rutaArchivo;
	}

	@Override
	public synchronized void guardar(Cita cita) {
		try (OutputStreamWriter fw = new OutputStreamWriter(new FileOutputStream(rutaArchivo, true),
				StandardCharsets.UTF_8)) {
			fw.write(cita.toLinea());
			fw.write(System.lineSeparator());
		} catch (IOException e) {
			System.err.println("No se pudo guardar la cita: " + e.getMessage());
		}
	}

	@Override
	public synchronized List<Cita> obtenerTodas() {
		List<Cita> citas = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(
				new InputStreamReader(new FileInputStream(rutaArchivo), StandardCharsets.UTF_8))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				if (linea.trim().isEmpty()) {
					continue;
				}
				Cita c = Cita.desdeLinea(linea);
				if (c != null) {
					citas.add(c);
				}
			}
		} catch (IOException e) {
			System.err.println("No se pudo leer el archivo de citas: " + e.getMessage());
		}
		return citas;
	}

	@Override
	public List<Cita> buscar(String tipoCriterio, String valor) {
		List<Cita> resultado = new ArrayList<>();
		String valorBuscado = valor == null ? "" : valor.trim().toLowerCase();

		for (Cita c : obtenerTodas()) {
			String campo;
			switch (tipoCriterio.toLowerCase()) {
			case "doctor":
				campo = c.getDoctor();
				break;
			case "especialidad":
				campo = c.getEspecialidad();
				break;
			case "paciente":
				campo = c.getPaciente();
				break;
			default:
				campo = "";
			}
			if (campo.toLowerCase().contains(valorBuscado)) {
				resultado.add(c);
			}
		}
		return resultado;
	}
}
