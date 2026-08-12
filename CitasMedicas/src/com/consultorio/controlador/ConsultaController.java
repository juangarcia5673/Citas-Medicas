package com.consultorio.controlador;

import com.consultorio.dao.CitaDAO;
import com.consultorio.modelo.Cita;
import com.consultorio.vista.ConsultaView;

import javax.swing.SwingUtilities;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ConsultaController implements ActionListener {

	private final ConsultaView vista;
	private final CitaDAO citaDAO;

	public ConsultaController(ConsultaView vista, CitaDAO citaDAO) {
		this.vista = vista;
		this.citaDAO = citaDAO;
		vista.addBuscarListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String tipo = vista.getTipoBusqueda();
		String valor = vista.getValorBusqueda();

		vista.mostrarCargando(true);

		Thread hiloBusqueda = new Thread(() -> {
			List<Cita> resultado = citaDAO.buscar(tipo, valor);
			SwingUtilities.invokeLater(() -> {
				vista.actualizarResultados(resultado);
				vista.mostrarCargando(false);
			});
		}, "hilo-busqueda-citas");

		hiloBusqueda.start();
	}
}
