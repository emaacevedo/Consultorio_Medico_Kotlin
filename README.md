# Consultorio Médico Kotlin — Clínica San Gabriel

Aplicación Android para la gestión de pacientes y citas médicas de la Clínica San Gabriel.

## Entrega 1 — Idea y Alcance

**Estudiante:** Emanuel Isaac Acevedo Quinteros  
**Carnet:** 29-2819-2019  
**Asignatura:** Técnicas de Producción Industrial de Software (Online)  

---

## Descripción

Aplicación móvil Android desarrollada en Kotlin para digitalizar la gestión del consultorio médico, eliminando el registro manual en cuadernos y reduciendo errores operativos.

## Pantallas implementadas

1. **Inicio de sesión** — Autenticación de usuario
2. **Panel principal (Dashboard)** — Resumen del día con acceso rápido
3. **Lista de pacientes** — Búsqueda y gestión de pacientes
4. **Registro/edición de paciente** — Formulario completo con datos médicos básicos
5. **Lista de citas médicas** — Historial de todas las citas
6. **Programar cita** — Formulario con selección de paciente, fecha y hora; valida conflictos de horario
7. **Agenda diaria** — Vista por fecha con integración de días festivos (API pública)
8. **Detalle de consulta** — Observaciones médicas, cambio de estado
9. **Reporte diario** — Resumen de citas por fecha
10. **Notificaciones** — Citas próximas (hoy y mañana)

## Funciones principales

- Registrar, editar y eliminar pacientes
- Programar consultas con validación de disponibilidad (sin duplicados)
- Consultar agenda por fecha
- Registrar observaciones de consulta
- Ver historial de citas por paciente
- Reporte diario de pacientes atendidos
- Consumo de API (días festivos de El Salvador via Nager.Date)

## Stack tecnológico

- **Lenguaje:** Kotlin
- **Arquitectura:** MVVM (ViewModel + LiveData)
- **Base de datos:** Room (SQLite)
- **Navegación:** Navigation Component + Safe Args
- **UI:** Material Design 3
- **API REST:** Retrofit 2 + OkHttp
- **Concurrencia:** Kotlin Coroutines

## Requisitos

- Android Studio Hedgehog o superior
- compileSdk 34 / minSdk 26
- Gradle 8.4

## Credenciales demo

| Usuario | Contraseña  |
|---------|-------------|
| admin   | clinica2024 |
