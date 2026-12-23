package com.saraalos.diariomascotas.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.saraalos.diariomascotas.R
import java.time.LocalDate
import java.time.Period

/**
 * Devuelve la edad como texto. No se guarda: se calcula desde la fecha de nacimiento.
 * Si no ha cumplido un año se muestra en meses.
 */

@Composable
fun textoEdad(fechaNacimiento: LocalDate): String {
    /** La edad no se guarda: se calcula desde la fecha de nacimiento.*/
    val periodo = Period.between(fechaNacimiento, LocalDate.now())
    return if (periodo.years > 0) {
        if (periodo.years == 1) stringResource(id = R.string.edadanyo)
        else stringResource(id = R.string.edadanyos, periodo.years)
    } else {
        if (periodo.months == 1) stringResource(id = R.string.edadmes)
        else stringResource(id = R.string.edadmeses, periodo.months)
    }
}