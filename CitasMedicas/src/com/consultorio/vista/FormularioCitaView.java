package com.consultorio.vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Vista principal: formulario de registro de citas. No contiene ninguna lógica
 * de negocio, solo arma la interfaz y expone sus componentes al controlador.
 */
public class FormularioCitaView extends JFrame {

	private final JComboBox<String> comboEspecialidad = new JComboBox<>();
	private final JComboBox<String> comboDoctor = new JComboBox<>();
	private final JTextField campoFecha = new JTextField(10);
	private final HoraField campoHora = new HoraField();
	private final MinutoField campoMinuto = new MinutoField();

	private final JTextField campoNombre = new JTextField(20);
	private final JTextField campoEdad = new JTextField(4);
	private final JComboBox<String> comboSexo = new JComboBox<>(new String[] { "Masculino", "Femenino" });
	private final JTextField campoSintoma = new JTextField(20);

	private final JButton btnGuardar = new JButton("Guardar cita");
	private final JButton btnConsultar = new JButton("Consultar");
	private final JButton btnLimpiar = new JButton("Limpiar");

	public FormularioCitaView() {
		super("Centro Médico - Registro de Citas");
		construirInterfaz();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);
	}

	private void construirInterfaz() {
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.anchor = GridBagConstraints.WEST;
		gbc.fill = GridBagConstraints.HORIZONTAL;

		int fila = 0;
		agregarFila(panel, gbc, fila++, "Especialidad:", comboEspecialidad);
		agregarFila(panel, gbc, fila++, "Doctor:", comboDoctor);
		agregarFila(panel, gbc, fila++, "Fecha (dd/mm/aaaa):", campoFecha);

		gbc.gridx = 0;
		gbc.gridy = fila;
		panel.add(new JLabel("Hora (8 - 17) / Minutos:"), gbc);
		JPanel panelHora = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
		panelHora.add(campoHora);
		panelHora.add(new JLabel(":"));
		panelHora.add(campoMinuto);
		gbc.gridx = 1;
		panel.add(panelHora, gbc);
		fila++;

		agregarFila(panel, gbc, fila++, "Nombre del paciente:", campoNombre);
		agregarFila(panel, gbc, fila++, "Edad:", campoEdad);
		agregarFila(panel, gbc, fila++, "Sexo:", comboSexo);
		agregarFila(panel, gbc, fila++, "Síntoma:", campoSintoma);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
		panelBotones.add(btnGuardar);
		panelBotones.add(btnConsultar);
		panelBotones.add(btnLimpiar);

		gbc.gridx = 0;
		gbc.gridy = fila;
		gbc.gridwidth = 2;
		panel.add(panelBotones, gbc);

		add(panel);
	}

	private void agregarFila(JPanel panel, GridBagConstraints gbc, int fila, String etiqueta, JComponent campo) {
		gbc.gridwidth = 1;
		gbc.gridx = 0;
		gbc.gridy = fila;
		panel.add(new JLabel(etiqueta), gbc);
		gbc.gridx = 1;
		panel.add(campo, gbc);
	}

	// ------- Métodos que usa el controlador -------

	public void addGuardarListener(ActionListener listener) {
		btnGuardar.addActionListener(listener);
	}

	public void addConsultarListener(ActionListener listener) {
		btnConsultar.addActionListener(listener);
	}

	public void addLimpiarListener(ActionListener listener) {
		btnLimpiar.addActionListener(listener);
	}

	public void addEspecialidadListener(ActionListener listener) {
		comboEspecialidad.addActionListener(listener);
	}

	public void cargarEspecialidades(java.util.List<String> especialidades) {
		comboEspecialidad.removeAllItems();
		for (String e : especialidades) {
			comboEspecialidad.addItem(e);
		}
	}

	public void cargarDoctores(java.util.List<String> doctores) {
		comboDoctor.removeAllItems();
		for (String d : doctores) {
			comboDoctor.addItem(d);
		}
	}

	public void limpiarFormulario() {
		campoFecha.setText("");
		campoHora.setText("");
		campoMinuto.setText("");
		campoNombre.setText("");
		campoEdad.setText("");
		campoSintoma.setText("");
		comboSexo.setSelectedIndex(0);
	}

	public void mostrarMensaje(String mensaje) {
		JOptionPane.showMessageDialog(this, mensaje);
	}

	public void mostrarError(String mensaje) {
		JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
	}

	public String getEspecialidadSeleccionada() {
		return (String) comboEspecialidad.getSelectedItem();
	}

	public String getDoctorSeleccionado() {
		return (String) comboDoctor.getSelectedItem();
	}

	public String getFecha() {
		return campoFecha.getText().trim();
	}

	public HoraField getCampoHora() {
		return campoHora;
	}

	public MinutoField getCampoMinuto() {
		return campoMinuto;
	}

	public String getNombrePaciente() {
		return campoNombre.getText().trim();
	}

	public String getEdadTexto() {
		return campoEdad.getText().trim();
	}

	public String getSexoSeleccionado() {
		return (String) comboSexo.getSelectedItem();
	}

	public String getSintoma() {
		return campoSintoma.getText().trim();
	}
}
