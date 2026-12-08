# 🐾 Diario de mascotas
Aplicación Android para llevar el seguimiento de la salud de las mascotas. Permite guardar la ficha de cada una, su historial veterinario (vacunas, visitas, peso y pruebas) y sus tratamientos activos con la pauta de cada uno.

> [!WARNING]
> **Proyecto en desarrollo.** Segundo proyecto del ciclo de DAM, trabajado por sprints.

### 🛠️ Tecnologías

- Kotlin
- Jetpack Compose (Material 3)
- Navigation Compose
- Room 3 (base de datos SQLite) 
- Android Studio
- Git/GitHub

### ✅ Requisitos funcionales

Como usuario de la app, quiero:

**Mascotas**

- Ver la lista de mis mascotas.
- Añadir una mascota con su foto y sus datos (nombre, especie, raza, sexo y fecha de nacimiento).
- Consultar la ficha de una mascota con su edad, su peso y un resumen de su historial y sus tratamientos.
- Editar y eliminar una mascota, con confirmación antes de eliminar.

**Historial**

- Añadir vacunas, visitas, pesos y pruebas.
- Consultar el historial ordenado por fecha y filtrado por tipo.
- Editar y eliminar registros.
- Ver en la lista de mascotas el próximo evento (vacuna, revisión,...).

**Tratamientos**

- Añadir tratamientos (medicamentos, suplementos, fisioterapia) con sus dosis, frecuencia y momentos del día.
- Consultar los tratamientos activos.
- Editar y eliminar tratamientos.

**General**

- Que mis datos se guarden en el móvil para no perderlos al cerrar la aplicación.
- Que la aplicación me avise si falta un dato obligatorio o una fecha no es válida.

### 🖥️ Interfaz

- **Pantalla de carga** con el logo.
- **Inicio:** lista de mascotas en tarjetas con foto, nombre, sexo, edad, peso y próximo evento. Botón "+" para añadir.
- **Ficha de la mascota:** foto, datos y dos tarjetas que llevan al historial y a los tratamientos. Botón para editar.
- **Historial:** registros con un color e icono por tipo y chips para filtrar.
- **Tratamientos:** pautas activas con su dosis, frecuencia y momentos del día.
- **Formularios** de mascota, registro y tratamiento. Al pulsar un elemento se abre su formulario de edición, desde el que también se puede eliminar.

### 🧩 Entidades

- **Mascota:** nombre, especie, raza, sexo, fecha de nacimiento y foto.
- **Registro del historial:** tipo (vacuna, visita, peso o prueba), fecha, título, detalle, peso y próxima fecha.
- **Tratamiento:** tipo (medicamento, suplemento, fisioterapia), nombre, dosis y unidad, frecuencia, momentos del día, fechas de inicio y fin, centro.

### ▶️ Cómo ejecutarlo

**Requisitos**

- Android Studio
- Emulador o móvil Android 8.1 o superior

**Pasos**

1. Clona el repositorio:

```bash
   git clone https://github.com/saraalosp-cmd/diarioMascotas.git
```

2. Abre la carpeta del proyecto en Android Studio y espera a que Gradle termine de sincronizar.
3. Ejecuta la aplicación en un emulador o en un móvil (botón ▶ *Run*).

No hace falta instalar ninguna base de datos: SQLite está integrada en Android.

### 📋 Estado del proyecto

**Implementadas (Sprint 1)**

- Pantalla de carga con el logo.
- Lista de mascotas ordenada por nombre, con su sexo, especie, raza y edad. Se actualiza sola al añadir, editar o eliminar.
- Añadir y editar mascotas con el mismo formulario (sin foto).
- Validación del formulario: campos obligatorios, solo letras en nombre y raza, y sin fechas futuras.
- Eliminar una mascota con confirmación.
- Los datos se guardan en el móvil con Room.

### ➡️ Próximos pasos (Sprint 2)

- Foto de la mascota desde la galería.
- Ficha de la mascota.
- Guardar el historial de cada mascota (vacunas, visitas, pesos y pruebas).
- Formulario para añadir y editar registros del historial.
- Consultar el historial ordenado por fecha.

### 👩‍💻 Autora
Sara Alós Plaza - 2º DAM <2026/2027>
[Repositorios](https://github.com/saraalosp-cmd)