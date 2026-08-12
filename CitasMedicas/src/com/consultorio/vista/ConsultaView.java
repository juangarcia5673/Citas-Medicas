package com.consultorio.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Vista de consulta de citas. Permite buscar por doctor, especialidad o
 * paciente, y muestra el resultado en una tabla.
 */
public class ConsultaView extends JFrame {

	private final JComboBox<String> comboTipo = new JComboBox<>(new String[] { "Doctor", "Especialidad", "Paciente" });
	private final JTextField campoValor = new JTextField(15);
	private final JButton btnBuscar = new JButton("Buscar");
	private final JLabel etiquetaEstado = new JLabel(" ");

	private final DefaultTableModel modeloTabla = new DefaultTableModel(
			new Object[] { "Especialidad", "Doctor", "Paciente", "Fecha", "Hora" }, 0) {
		@Override
		public boolean isCellEditable(int row, int column) {
			return false;
		}
	};
	private final JTable tabla = new JTable(modeloTabla);

	public ConsultaView() {
		super("Consulta de citas");
		construirInterfaz();
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(650, 400);
		setLocationRelativeTo(null);
	}

	private void construirInterfaz() {
		JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
		panelSuperior.add(new JLabel("Buscar por:"));
		panelSuperior.add(comboTipo);
		panelSuperior.add(campoValor);
		panelSuperior.add(btnBuscar);
		panelSuperior.add(etiquetaEstado);

		add(panelSuperior, BorderLayout.NORTH);
		add(new JScrollPane(tabla), BorderLayout.CENTER);
	}

	public void addBuscarListener(ActionListener listener) {
		btnBuscar.addActionListener(listener);
	}

	public String getTipoBusqueda() {
		return (String) comboTipo.getSelectedItem();
	}

	public String getValorBusqueda() {
		return campoValor.getText().trim();
	}

	public void mostrarCargando(boolean cargando) {
		etiquetaEstado.setText(cargando ? "Buscando..." : " ");
		btnBuscar.setEnabled(!cargando);
	}

	public void actualizarResultados(List<com.consultorio.modelo.Cita> citas) {
		modeloTabla.setRowCount(0);
		for (com.consultorio.modelo.Cita c : citas) {
			modeloTabla.addRow(
					new Object[] { c.getEspecialidad(), c.getDoctor(), c.getPaciente(), c.getFecha(), c.getHora() });
		}
	}
}
