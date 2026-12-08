package com.saraalos.diariomascotas.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.saraalos.diariomascotas.R
import com.saraalos.diariomascotas.data.Mascota
import com.saraalos.diariomascotas.ui.navigation.Routes
import com.saraalos.diariomascotas.ui.components.MascotaCard
import com.saraalos.diariomascotas.ui.layout.AppScaffold
import com.saraalos.diariomascotas.ui.viewmodel.MascotaViewModel

/**
 * Pantalla principal: lista de mascotas.
 * Si no hay ninguna, muestra un mensaje, el botón + abre el formulario para crear una.
 */

@Composable
fun InicioScreen (
    navController: NavController,
    mascotaViewModel: MascotaViewModel
) {

    // Se actualiza sola cada vez que cambia la tabla (Flow de Room -> StateFlow del ViewModel)
    val mascotas: List<Mascota> by mascotaViewModel.mascotas.collectAsState()

    AppScaffold(
        title = stringResource(id = R.string.inicio),
        navController = navController,
        floatingActionButton = {
            FloatingActionButton(
                // Sin id -> mascotaId = 0 -> mascota nueva
                onClick = { navController.navigate(Routes.FormularioMascota())}
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(id = R.string.añadir)
                    )
            }
        }
    ) {paddingValues ->
        if (mascotas.isEmpty()) {
            Column (
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text (text = stringResource(id = R.string.listaVacia))
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(paddingValues),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(mascotas) {mascota ->
                    MascotaCard(
                        mascota = mascota,
                        // Sprint 2: abrir la ficha en lugar del formulario de edición
                        onClick = { navController.navigate(Routes.FormularioMascota(mascota.id))}
                    )
                }
            }
        }
    }
}