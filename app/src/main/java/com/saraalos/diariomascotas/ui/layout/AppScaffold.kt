package com.saraalos.diariomascotas.ui.layout

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

/**
 * Estructura común de todas las pantallas: barra superior con título, flecha
 * para volver (si hay pantalla anterior) y botón flotante opcional.
 *
 * @param title texto de la barra superior
 * @param navController se usa para saber si hay pantalla anterior y para volver
 * @param actions icono a la derecha de la barra (papelera al editar). Opcional.
 * @param floatingActionButton botón flotante para añadir mascota. Opcional.
 * @param content contenido de la pantalla, recibe el padding para no quedar debajo de la barra.
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(
    title:String,
    navController: NavController,
    actions: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    content: @Composable (paddingValues: PaddingValues) -> Unit
) {
    Scaffold (
        topBar = {
            TopAppBar(
                title = {
                    Text (
                        text = title,
                        style = MaterialTheme.typography.titleLarge
                    )
                },

                navigationIcon = {
                    // Solo hay flecha si hay una pantalla a la que volver
                    if (navController.previousBackStackEntry != null) {
                        IconButton(onClick = {
                            navController.popBackStack()
                        }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Volver"
                            )
                        }
                    }
                },
                actions = { actions() }
            )
        },
        floatingActionButton = floatingActionButton
    ) {
        paddingValues -> content(paddingValues)
    }
}
