package com.saraalos.diariomascotas.ui.screens.components

import androidx.compose.foundation.Image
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
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.saraalos.diariomascotas.R
import com.saraalos.diariomascotas.data.Especie
import com.saraalos.diariomascotas.data.Mascota
import com.saraalos.diariomascotas.data.Sexo
import com.saraalos.diariomascotas.ui.theme.DiarioMascotasTheme
import java.time.LocalDate
import java.time.Period

@Composable
fun MascotaCard (
    mascota: Mascota
) {
    Card{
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

                Row (

                ) {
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

                Row (

                ) {
                    // === EDAD Y PESO ===
                    val edad = Period.between(mascota.fechaNacimiento, LocalDate.now()).years

                    Text(
                        text = stringResource(id = R.string.edad, edad),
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

            Icon(
                Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null
                )
            }
        }
}



@Preview(showBackground = true)
@Composable
fun MascotaCardPreview() {
    DiarioMascotasTheme {
        MascotaCard(
            mascota = Mascota(
                nombre = "Riki",
                especie = Especie.PERRO,
                raza = "Mestizo",
                sexo = Sexo.MACHO,
                fechaNacimiento = LocalDate.of(2019, 3, 2)
            )
        )
    }
}