package com.consultorio.principal;

import com.consultorio.controlador.CitaController;
import com.consultorio.dao.CitaDAO;
import com.consultorio.dao.CitaDAOArchivo;
import com.consultorio.dao.DoctorDAO;
import com.consultorio.dao.DoctorDAOArchivo;
import com.consultorio.vista.FormularioCitaView;

import javax.swing.SwingUtilities;
import java.io.File;
import java.io.IOException;

public class Main {

	public static void main(String[] args) {
		// Aseguramos que existan los archivos de datos antes de arrancar la GUI.
		prepararArchivos();

		SwingUtilities.invokeLater(() -> {
			DoctorDAO doctorDAO = new DoctorDAOArchivo("data/doctores.txt");
			CitaDAO citaDAO = new CitaDAOArchivo("data/citas.txt");

			FormularioCitaView vista = new FormularioCitaView();
			new CitaController(vista, doctorDAO, citaDAO);

			vista.setVisible(true);
		});
	}

	private static void prepararArchivos() {
		File carpetaData = new File("data");
		if (!carpetaData.exists()) {
			carpetaData.mkdirs();
		}
		File citas = new File("data/citas.txt");
		if (!citas.exists()) {
			try {
				citas.createNewFile();
			} catch (IOException e) {
				System.err.println("No se pudo crear data/citas.txt: " + e.getMessage());
			}
		}
	}
}
