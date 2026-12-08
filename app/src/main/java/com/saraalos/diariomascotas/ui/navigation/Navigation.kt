package com.saraalos.diariomascotas.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.saraalos.diariomascotas.ui.screens.FormularioMascotaScreen
import com.saraalos.diariomascotas.ui.screens.InicioScreen
import com.saraalos.diariomascotas.ui.viewmodel.MascotaViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()
    val mascotaViewModel: MascotaViewModel = viewModel(factory = MascotaViewModel.Factory)

    NavHost(
        navController = navController,
        startDestination = Routes.Inicio
    ) {
        composable<Routes.Inicio> {
            InicioScreen(navController, mascotaViewModel)
        }

        composable<Routes.FormularioMascota> {backStackEntry ->
            val ruta = backStackEntry.toRoute<Routes.FormularioMascota>()
            FormularioMascotaScreen(navController, mascotaViewModel, ruta.mascotaId)
        }
    }
}