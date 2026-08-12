package com.consultorio.controlador;

import com.consultorio.dao.CitaDAO;
import com.consultorio.dao.DoctorDAO;
import com.consultorio.modelo.Cita;
import com.consultorio.modelo.Doctor;
import com.consultorio.modelo.Paciente;
import com.consultorio.validacion.HorarioValidatorImpl;
import com.consultorio.validacion.ValidadorHorario;
import com.consultorio.vista.ConsultaView;
import com.consultorio.vista.FormularioCitaView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CitaController implements ActionListener {

	private final FormularioCitaView vista;
	private final DoctorDAO doctorDAO;
	private final CitaDAO citaDAO;
	private final ValidadorHorario validadorHorario = new HorarioValidatorImpl();

	public CitaController(FormularioCitaView vista, DoctorDAO doctorDAO, CitaDAO citaDAO) {
		this.vista = vista;
		this.doctorDAO = doctorDAO;
		this.citaDAO = citaDAO;

		vista.addGuardarListener(this);
		vista.addConsultarListener(this);
		vista.addEspecialidadListener(e -> cargarDoctoresDeEspecialidadActual());
		vista.addLimpiarListener(e -> vista.limpiarFormulario());

		inicializarEspecialidades();
	}

	private void inicializarEspecialidades() {
		vista.cargarEspecialidades(doctorDAO.obtenerEspecialidades());
		cargarDoctoresDeEspecialidadActual();
	}

	private void cargarDoctoresDeEspecialidadActual() {
		String especialidad = vista.getEspecialidadSeleccionada();
		if (especialidad == null) {
			return;
		}
		java.util.List<String> nombres = new java.util.ArrayList<>();
		for (Doctor d : doctorDAO.obtenerPorEspecialidad(especialidad)) {
			nombres.add(d.getNombre());
		}
		vista.cargarDoctores(nombres);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String comando = e.getActionCommand();
		if ("Guardar cita".equals(comando)) {
			guardarCita();
		} else if ("Consultar".equals(comando)) {
			abrirVentanaConsulta();
		}
	}

	private void guardarCita() {
		String especialidad = vista.getEspecialidadSeleccionada();
		String doctor = vista.getDoctorSeleccionado();
		String fecha = vista.getFecha();
		int hora = vista.getCampoHora().getHoraComoNumero();
		int minuto = vista.getCampoMinuto().getMinutoComoNumero();
		String nombrePaciente = vista.getNombrePaciente();
		String edadTexto = vista.getEdadTexto();
		String sexo = vista.getSexoSeleccionado();
		String sintoma = vista.getSintoma();

		if (especialidad == null || doctor == null || fecha.isEmpty() || nombrePaciente.isEmpty() || edadTexto.isEmpty()
				|| sintoma.isEmpty()) {
			vista.mostrarError("Por favor complete todos los campos.");
			return;
		}

		if (!validadorHorario.validarHora(hora)) {
			vista.mostrarError("La hora debe estar entre 8 y 17.");
			return;
		}

		if (!validadorHorario.validarMinuto(minuto)) {
			vista.mostrarError("Los minutos solo pueden ser 0, 15, 30 o 45.");
			return;
		}

		int edad;
		try {
			edad = Integer.parseInt(edadTexto);
		} catch (NumberFormatException ex) {
			vista.mostrarError("La edad debe ser un número.");
			return;
		}

		Paciente paciente = new Paciente(nombrePaciente, edad, sexo, sintoma);
		String horaFormateada = String.format("%02d:%02d", hora, minuto);

		Cita cita = new Cita(especialidad, doctor, paciente.getNombre(), fecha, horaFormateada);
		citaDAO.guardar(cita);

		vista.mostrarMensaje("Cita registrada correctamente para " + paciente.getNombre() + ".");
		vista.limpiarFormulario();
	}

	private void abrirVentanaConsulta() {
		ConsultaView consultaView = new ConsultaView();
		new ConsultaController(consultaView, citaDAO);
		consultaView.setVisible(true);
	}
}
