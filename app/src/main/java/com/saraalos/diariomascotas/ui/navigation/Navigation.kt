package com.saraalos.diariomascotas.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.saraalos.diariomascotas.ui.screens.FormularioMascotaScreen
import com.saraalos.diariomascotas.ui.screens.InicioScreen
import com.saraalos.diariomascotas.ui.screens.ficha.FichaScreen
import com.saraalos.diariomascotas.ui.viewmodel.MascotaViewModel

/**
 * Navegación de la app: define qué pantalla corresponde a cada ruta de [Routes].
 * La app arranca en Inicio (la pantalla de carga la muestra el sistema antes).
 */

@Composable
fun Navigation() {
    val navController = rememberNavController()

    // Se crea aquí una sola vez y se comparte entre las pantallas de mascotas.
    // Necesita la factory porque el ViewModel recibe el DAO en su constructor.
    val mascotaViewModel: MascotaViewModel = viewModel(factory = MascotaViewModel.Factory)

    NavHost(
        navController = navController,
        startDestination = Routes.Inicio
    ) {
        composable<Routes.Inicio> {
            InicioScreen(navController, mascotaViewModel)
        }
        // El mismo formulario sirve para crear (mascotaId = 0) y editar (id de la mascota)
        composable<Routes.FormularioMascota> {backStackEntry ->
            val ruta = backStackEntry.toRoute<Routes.FormularioMascota>()
            FormularioMascotaScreen(navController, mascotaViewModel, ruta.mascotaId)
        }

        // Ficha: lee el id de la ruta para saber qué mascota mostrar
        composable<Routes.Ficha> {backStackEntry ->
            val ruta = backStackEntry.toRoute<Routes.Ficha>()
            FichaScreen(navController, mascotaViewModel, ruta.mascotaId) }
        }
}