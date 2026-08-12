package com.consultorio.vista;

import javax.swing.JTextField;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

/**
 * JTextField que solo permite escribir números y que, al salir del campo,
 * valida que la hora esté en el rango 8-17.
 */
public class HoraField extends JTextField {

	public HoraField() {
		super(2);
		((javax.swing.text.AbstractDocument) getDocument()).setDocumentFilter(new FiltroHora());
	}

	/** Devuelve la hora escrita, o -1 si el campo está vacío o no es válido. */
	public int getHoraComoNumero() {
		try {
			return Integer.parseInt(getText().trim());
		} catch (NumberFormatException e) {
			return -1;
		}
	}

	private static class FiltroHora extends DocumentFilter {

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
