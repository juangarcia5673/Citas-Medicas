package com.consultorio.dao;

import com.consultorio.modelo.Doctor;
import java.util.List;

public interface DoctorDAO {

	List<Doctor> obtenerTodos();

	List<Doctor> obtenerPorEspecialidad(String especialidad);

	List<String> obtenerEspecialidades();
}
