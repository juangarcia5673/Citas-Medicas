# Sistema de Citas Médicas

Aplicación de escritorio en Java (Swing) para la gestión de citas de un
centro médico, desarrollada con arquitectura **MVC**.

## Estructura del proyecto

```
src/com/consultorio/
 ├── modelo/         Consultorio (superclase), Doctor, Paciente, Cita
 ├── validacion/      Interfaz ValidadorHorario + implementación
 ├── dao/             DoctorDAO / CitaDAO (interfaces) + implementación en archivo
 ├── vista/           FormularioCitaView, ConsultaView, HoraField, MinutoField
 ├── controlador/     CitaController, ConsultaController
 └── principal/       Main.java (punto de entrada)
data/
 ├── doctores.txt     Catálogo de doctores por especialidad (precargado)
 └── citas.txt        Aquí se guardan las citas (se abre siempre en modo "append")
```


