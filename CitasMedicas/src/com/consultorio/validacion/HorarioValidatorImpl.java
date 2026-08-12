package com.consultorio.validacion;

public class HorarioValidatorImpl implements ValidadorHorario {

	private static final int HORA_MIN = 8;
	private static final int HORA_MAX = 17;
	private static final int[] MINUTOS_VALIDOS = { 0, 15, 30, 45 };

	@Override
	public boolean validarHora(int hora) {
		return hora >= HORA_MIN && hora <= HORA_MAX;
	}

	@Override
	public boolean validarMinuto(int minuto) {
		for (int m : MINUTOS_VALIDOS) {
			if (m == minuto) {
				return true;
			}
		}
		return false;
	}
}
