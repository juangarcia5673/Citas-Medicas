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

## Cómo importarlo en Eclipse

1. Abre Eclipse → **File → Open Projects from File System...**
2. Selecciona la carpeta `CitasMedicas`.
3. Eclipse detecta automáticamente la carpeta `src` como código fuente.
4. Click derecho sobre `Main.java` (en `com.consultorio.principal`) → **Run As → Java Application**.
5. Verifica que la carpeta `data/` quede en la raíz del proyecto (donde Eclipse
   ejecuta la app) para que encuentre `doctores.txt`.

## Cómo funciona

- Al abrir, el combo **Especialidad** se llena leyendo `data/doctores.txt`. Al
  elegir una especialidad, el combo **Doctor** se recarga automáticamente con
  los doctores de esa especialidad.
- Los campos de **Hora** y **Minutos** solo aceptan números; al guardar se
  valida que la hora esté entre 8 y 17, y que los minutos sean 0, 15, 30 o 45
  (esta regla vive en la interfaz `ValidadorHorario`).
- Al presionar **Guardar cita**, el controlador arma un `Paciente` y una
  `Cita`, y el DAO la agrega (append) a `data/citas.txt` sin borrar las
  citas anteriores.
- El botón **Consultar** abre una ventana nueva donde puedes buscar por
  Doctor, Especialidad o Paciente. La búsqueda corre en un **hilo (Thread)**
  aparte para no congelar la interfaz, y el resultado se muestra en una
  tabla.

## Subir a GitHub

```bash
cd CitasMedicas
git init
git add .
git commit -m "Sistema de citas médicas - Examen remedial"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/citas-medicas.git
git push -u origin main
```
