package com.saraalos.diariomascotas.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Male
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.saraalos.diariomascotas.R
import com.saraalos.diariomascotas.data.Mascota
import com.saraalos.diariomascotas.data.Sexo
import java.time.LocalDate
import java.time.Period

/**
 * Tarjeta de una mascota para la lista de Inicio.
 * Muestra imagen, nombre con su sexo, especie, raza, edad y peso.
 *
 * @param mascota la mascota que se pinta
 * @param onClick qué hace al pulsar la tarjeta (lo decie la pantalla que la usa)
 */

@Composable
fun MascotaCard (
    mascota: Mascota,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick
    ){
        Row (
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ){
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
            ) {
                Icon(
                    imageVector = Icons.Default.Pets,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            Column(
                horizontalAlignment = Alignment.Start,
                /** weight(1f): ocupa el espacio sobrante y empuja la flecha al borde derecho. */
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // === NOMBRE Y SEXO ===

                    Text(
                        text = mascota.nombre,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.width(3.dp))

                    Icon(
                        imageVector =
                            if (mascota.sexo == Sexo.MACHO) {Icons.Default.Male}
                            else Icons.Default.Female,
                        contentDescription = mascota.sexo.texto,
                        Modifier.size(15.dp)
                    )
                }

                Row {
                    // === ESPECIE Y RAZA ===

                    Text(
                        text = mascota.especie.texto,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.width(3.dp))

                    Text(
                        text = "·",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.width(3.dp))

                    Text(
                        text = mascota.raza,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row {
                    // === EDAD Y PESO ===

                    /** La edad no se guarda: se calcula desde la fecha de nacimiento.*/
                    val periodo = Period.between(mascota.fechaNacimiento, LocalDate.now())
                    val textoEdad = if (periodo.years > 0) {
                        if (periodo.years == 1) stringResource(id = R.string.edadanyo)
                        else stringResource(id = R.string.edadanyos, periodo.years)
                    } else {
                        if (periodo.months == 1) stringResource(id = R.string.edadmes)
                        else stringResource(id = R.string.edadmeses, periodo.months)
                    }

                    Text(
                        text = textoEdad,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.width(3.dp))

                    Text(
                        text = "·",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.width(3.dp))

                    //Text(
                      //  text = mascota.peso,
                        //fontSize = 10.sp,
                    //)
                }
            }

            /** Solo indica que la tarjeta se puede pulsar, la acción la hace la Card entera. */
            Icon(
                Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null
                )
            }
        }
}
