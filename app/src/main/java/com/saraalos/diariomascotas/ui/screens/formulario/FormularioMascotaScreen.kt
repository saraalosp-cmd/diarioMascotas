package com.saraalos.diariomascotas.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.saraalos.diariomascotas.R
import com.saraalos.diariomascotas.data.Especie
import com.saraalos.diariomascotas.data.Mascota
import com.saraalos.diariomascotas.data.Sexo
import com.saraalos.diariomascotas.ui.components.FotoMascota
import com.saraalos.diariomascotas.ui.layout.AppScaffold
import com.saraalos.diariomascotas.ui.navigation.Routes
import com.saraalos.diariomascotas.ui.viewmodel.MascotaViewModel
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.Instant

/**
 * Formulario para crear o editar una mascota.
 * - mascotaId = 0: mascota nueva (campos vacíos, Guardar inserta)
 * - mascotaId != 0: edición (carga sus datos, Guardar actualiza y aparece la papelera para eliminar)
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioMascotaScreen (
    navController: NavController,
    mascotaViewModel: MascotaViewModel,
    mascotaId: Long
){

    // rememberSaveable: los datos se conservan al girar la pantalla
    var nombre by rememberSaveable { mutableStateOf("") }
    var especie by rememberSaveable { mutableStateOf<Especie?>(null) }
    var raza by rememberSaveable { mutableStateOf("Mestizo") }
    var sexo by rememberSaveable { mutableStateOf<Sexo?>(null) }
    var fechaNacimiento by rememberSaveable { mutableStateOf<LocalDate?>(null) }
    var mostrarCalendario by rememberSaveable { mutableStateOf(false) }
    var foto by rememberSaveable{ mutableStateOf<String?>(null) }

    // Solo se pueden elegir fechas hasta hoy (no hay nacimientos en el futuro)
    val datePickerState = rememberDatePickerState(
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long) =
                utcTimeMillis <= System.currentTimeMillis()
        }
    )

    var especieExpandida by rememberSaveable { mutableStateOf(false)}
    var mostrarDialogo by rememberSaveable { mutableStateOf(false) }
    var datosCargados by rememberSaveable { mutableStateOf(false) }
    var errores by rememberSaveable { mutableStateOf(false) }

    // Solo letras (con tildes y ñ) y espacios
    val regexSoloLetrasYEspacios = remember { Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ\\s]+$") }

    // Comprueba si todos los campos requeridos están rellenos
    val isFormComplete = nombre.isNotBlank() &&
            especie!= null &&
            fechaNacimiento != null &&
            sexo != null

    // Al editar, carga la mascota una sola vez; datosCargados evita machacar los
    // cambios del usuario si se gira la pantalla.
    LaunchedEffect(mascotaId){
        if(mascotaId != 0L && !datosCargados) {
            mascotaViewModel.obtenerMascota(mascotaId)?.let { m->
                nombre = m.nombre
                especie = m.especie
                raza = m.raza
                sexo = m.sexo
                fechaNacimiento = m.fechaNacimiento
                foto = m.foto
            }
            datosCargados = true
        }
    }

    // Selector de fotos del sistema. takePersistableUriPermission conserva el permiso de lectura
    // aunque se cierre la app; si no, la foto dejaría de verse al volver a abrirla.
    val context = LocalContext.current
    val selectorFoto = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) {uri ->
        if (uri != null) {
            context.contentResolver.takePersistableUriPermission(
                uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
            foto = uri.toString()
        }
    }

    AppScaffold(
        title = if (mascotaId == 0L) stringResource(id = R.string.nueva)
                else stringResource(id = R.string.editar),
        navController = navController,
        actions = {
            if (mascotaId != 0L) {
                IconButton(
                    onClick = { mostrarDialogo = true}
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = stringResource(id = R.string.eliminar)
                    )
                }
            }
        }
    ) {paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(25.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start
        ) {
            // === FOTO ===
            // todavía se está rellenando
            FotoMascota(
                foto = foto,
                nombre = nombre,
                tamano = 100.dp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable {
                        selectorFoto.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    }
            )


            Spacer(modifier = Modifier.height(25.dp))

            // === NOMBRE ===
            Text(
                text = stringResource(id = R.string.nombre),
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(modifier = Modifier.height(5.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nuevoNombre ->
                    if (nuevoNombre.isEmpty() || nuevoNombre.matches(regexSoloLetrasYEspacios)) {
                        nombre = nuevoNombre
                    }
                },
                isError = errores && nombre.isBlank(),
                supportingText = {
                    if (errores && nombre.isBlank()) {
                        Text(
                            stringResource(id = R.string.error)
                        )
                    }
                },
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.nombreph)
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            // === ESPECIE ===
            Text(
                text = stringResource(id = R.string.especie),
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(modifier = Modifier.height(5.dp))

            ExposedDropdownMenuBox(
                expanded = especieExpandida,
                onExpandedChange = {
                    especieExpandida = it
                }
            ) {
                OutlinedTextField(
                    value = especie?.texto ?: "",
                    onValueChange = { },
                    readOnly = true,
                    isError = errores && especie == null,
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = especieExpandida
                        )
                    },
                    supportingText = {
                        if (errores && especie == null) {
                            Text(
                                stringResource(id = R.string.error)
                            )
                        }
                    },
                    placeholder = {
                        Text(
                            text = stringResource(id = R.string.especieph)
                        )
                    },
                    modifier = Modifier
                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = especieExpandida,
                    onDismissRequest = {
                        especieExpandida = false
                    }
                ) {
                    Especie.entries.forEach { opcion ->
                        DropdownMenuItem(
                            text = {
                                Text (opcion.texto)
                            },
                            onClick = {
                                especie = opcion
                                especieExpandida = false
                            }
                        )
                    }
                }
            }


            Spacer(modifier = Modifier.height(10.dp))

            // === RAZA ===
            Text(
                text = stringResource(id = R.string.raza),
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(modifier = Modifier.height(5.dp))

            OutlinedTextField(
                value = raza,
                onValueChange = { nuevaEspecie ->
                    if (nuevaEspecie.isEmpty() || nuevaEspecie.matches(regexSoloLetrasYEspacios)) {
                        raza = nuevaEspecie
                    }
                },
                supportingText = {},
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.razaph)
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            // === FECHA NACIMIENTO ===
            Text(
                text = stringResource(id = R.string.nac),
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(modifier = Modifier.height(5.dp))

            OutlinedTextField(
                value = fechaNacimiento?.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) ?: "",
                onValueChange = {},
                readOnly = true,
                isError = errores && fechaNacimiento == null,
                supportingText = {
                    if (errores && fechaNacimiento == null) {
                        Text(
                            stringResource(id = R.string.error)
                        )
                    }
                },
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.nacph),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            mostrarCalendario = true
                        }
                    ) {
                        Icon(
                            Icons.Default.DateRange,
                            contentDescription = "Elegir fecha"
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            if (mostrarCalendario) {
                DatePickerDialog(
                    onDismissRequest = { mostrarCalendario = false },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                datePickerState.selectedDateMillis?.let { millis ->
                                    // El DatePicker devuelve milisegundos en UTC, se convierten a LocalDate
                                    fechaNacimiento = Instant.ofEpochMilli(millis)
                                        .atZone(ZoneOffset.UTC)
                                        .toLocalDate()
                                }
                                mostrarCalendario = false
                            }
                        ) {
                            Text(stringResource(id = R.string.aceptar))
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = { mostrarCalendario = false }
                        ) {
                            Text(stringResource(id = R.string.cancelar))
                        }
                    }
                ) {
                    DatePicker(state = datePickerState)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // === SEXO ===
            Text(
                text = stringResource(id = R.string.sexo),
                style = MaterialTheme.typography.labelLarge
            )

            Row(Modifier.selectableGroup()) {
                Sexo.entries.forEach { option ->
                    Row(
                        modifier = Modifier
                            .height(35.dp)
                            .selectable(
                                selected = (sexo == option),
                                onClick = { sexo = option },
                                role = Role.RadioButton
                            )
                            .padding(horizontal = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            modifier = Modifier.padding(end = 8.dp),
                            selected = (sexo == option),
                            onClick = null,
                        )
                        Text(
                            text = option.texto,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            if (errores && sexo == null) {
                Text(
                    text = stringResource(id = R.string.error),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            // === BOTONES ===

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                // === CANCELAR ===
                OutlinedButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    Text(
                        text = stringResource(id = R.string.cancelar)
                    )
                }

                Spacer(modifier = Modifier.width(15.dp))

                // === GUARDAR ===
                Button(
                    onClick = {
                        if (isFormComplete) {
                            val mascota = Mascota(
                                id = mascotaId,
                                nombre = nombre.trim(),
                                // !! es seguro: isFormComplete ya ha comprobado que no son null
                                especie = especie!!,
                                raza = raza.ifBlank{"Mestizo"},
                                fechaNacimiento = fechaNacimiento!!,
                                sexo = sexo!!,
                                foto = foto
                            )
                            // id = 0 -> Room genera uno nuevo; id existente -> actualiza la fila
                            if (mascotaId == 0L) {
                                mascotaViewModel.guardarMascota(mascota)
                            } else {
                                mascotaViewModel.actualizarMascota(mascota)
                            }
                            navController.popBackStack()
                        } else {
                            errores = true
                        }
                    }
                ) {
                    Text(
                        text = stringResource(id = R.string.guardar)
                    )
                }

                if (mostrarDialogo) {
                    AlertDialog(
                        onDismissRequest = { mostrarDialogo = false},
                        title = {
                            Text(
                                stringResource(id = R.string.eliminarMascota)
                            )
                        },
                        text = {
                            Text(
                                stringResource(id= R.string.confirmar, nombre)
                            )
                        },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    mascotaViewModel.eliminarMascota(mascotaId)
                                    mostrarDialogo = false
                                    // Al eliminar se vuelve a Inicio, saltándose la ficha de la mascota borrada.
                                    navController.popBackStack(Routes.Inicio, inclusive = false)
                                }
                            ) {
                                Text(
                                    text = stringResource(id = R.string.eliminarMascota),
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                        dismissButton = {
                            TextButton(
                                onClick = {mostrarDialogo = false}
                            ) {
                                Text(stringResource(id = R.string.cancelar))
                            }
                        }
                    )
                }
            }
        }
    }
}
