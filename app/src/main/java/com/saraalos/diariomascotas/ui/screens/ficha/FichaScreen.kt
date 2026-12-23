package com.saraalos.diariomascotas.ui.screens.ficha

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Male
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.saraalos.diariomascotas.R
import com.saraalos.diariomascotas.data.Sexo
import com.saraalos.diariomascotas.ui.components.DatoFicha
import com.saraalos.diariomascotas.ui.components.FotoMascota
import com.saraalos.diariomascotas.ui.components.textoEdad
import com.saraalos.diariomascotas.ui.layout.AppScaffold
import com.saraalos.diariomascotas.ui.navigation.Routes
import com.saraalos.diariomascotas.ui.viewmodel.MascotaViewModel
import java.time.format.DateTimeFormatter

/**
 * Ficha de una mascota: foto, nombre, especie y raza, y sus datos (edad, peso y nacimiento).
 * El lápiz abre el formulario de edición.
 */

@Composable
fun FichaScreen(
    navController: NavController,
    mascotaViewModel: MascotaViewModel,
    mascotaId: Long
) {
    // remember: se crea el Flow una sola vez por mascota, no en cada redibujado
    val mascota by remember(mascotaId) { mascotaViewModel.observarMascota(mascotaId) }.collectAsState(initial=null)
    // Mientras Room responde (o si se ha eliminado la imagen) es null: no pinta nada
    val m = mascota ?: return

    AppScaffold(
        title = "",
        navController = navController,
        actions = {
            IconButton(
                onClick = {
                    navController.navigate(Routes.FormularioMascota(m.id))
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = stringResource(id = R.string.editar)
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(25.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // === FOTO ===
            FotoMascota(
                foto = m.foto,
                nombre = m.nombre,
                tamano = 140.dp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // === NOMBRE Y SEXO ===
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = m.nombre,
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.width(4.dp))

                Icon(
                    imageVector =
                        if (m.sexo == Sexo.MACHO) {Icons.Default.Male}
                        else Icons.Default.Female,
                    contentDescription = m.sexo.texto,
                    Modifier.size(20.dp)
                )
            }

            // === ESPECIE Y RAZA ===
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = m.especie.texto,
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
                    text = m.raza,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // === DATOS ===
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DatoFicha(
                    valor = textoEdad(m.fechaNacimiento),
                    etiqueta = stringResource(id = R.string.edadStr),
                    modifier = Modifier.weight(1f)
                )

                DatoFicha(
                    valor = "-",
                    etiqueta = stringResource(id = R.string.pesoStr),
                    modifier = Modifier.weight(1f)
                )

                DatoFicha(
                    valor = m.fechaNacimiento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                    etiqueta = stringResource(id = R.string.nacimientoStr),
                    modifier = Modifier.weight(1f)
                )

            }
            // === TARJETAS ===

        }
    }
}

