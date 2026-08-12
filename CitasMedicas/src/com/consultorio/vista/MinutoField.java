package com.consultorio.vista;

import javax.swing.JTextField;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

/**
 * JTextField para los minutos. Solo acepta dígitos mientras se escribe; la
 * validación final (que sea 0, 15, 30 o 45) la realiza el ValidadorHorario
 * cuando se guarda la cita.
 */
public class MinutoField extends JTextField {

	public MinutoField() {
		super(2);
		((javax.swing.text.AbstractDocument) getDocument()).setDocumentFilter(new FiltroMinuto());
	}

	public int getMinutoComoNumero() {
		try {
			return Integer.parseInt(getText().trim());
		} catch (NumberFormatException e) {
			return -1;
		}
	}

	private static class FiltroMinuto extends DocumentFilter {

		@Override
		public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
				throws BadLocationException {
			replace(fb, offset, 0, string, attr);
		}

		@Override
		public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
				throws BadLocationException {
			if (text == null) {
				return;
			}
			String actual = fb.getDocument().getText(0, fb.getDocument().getLength());
			String nuevoTexto = actual.substring(0, offset) + text + actual.substring(offset + length);

			if (!nuevoTexto.matches("\\d{0,2}")) {
				return;
			}
			super.replace(fb, offset, length, text, attrs);
		}
	}
}
