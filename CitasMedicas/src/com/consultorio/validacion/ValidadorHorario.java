package com.consultorio.validacion;

/**
 * Interfaz que controla las reglas de negocio para la hora y los minutos de una
 * cita. La hora debe estar entre 8 y 17, y los minutos solo pueden ser 0, 15,
 * 30 o 45.
 */
public interface ValidadorHorario {

	boolean validarHora(int hora);

	boolean validarMinuto(int minuto);
}
