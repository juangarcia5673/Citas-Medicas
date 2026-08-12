package com.consultorio.dao;

import com.consultorio.modelo.Cita;
import java.util.List;

public interface CitaDAO {

	void guardar(Cita cita);

	List<Cita> obtenerTodas();

	/**
	 * Busca citas de acuerdo a un tipo de criterio ("doctor", "especialidad" o
	 * "paciente") y un valor de búsqueda.
	 */
	List<Cita> buscar(String tipoCriterio, String valor);
}
