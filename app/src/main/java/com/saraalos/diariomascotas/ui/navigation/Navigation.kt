package com.saraalos.diariomascotas.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.saraalos.diariomascotas.ui.screens.FormularioMascotaScreen
import com.saraalos.diariomascotas.ui.screens.InicioScreen
import com.saraalos.diariomascotas.ui.screens.InicioViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()
    val inicioViewModel: InicioViewModel = viewModel(factory = InicioViewModel.Factory)

    NavHost(
        navController = navController,
        startDestination = Routes.Inicio
    ) {
        composable<Routes.Inicio> {
            InicioScreen(navController, inicioViewModel)
        }

        composable<Routes.FormularioMascota> {
            FormularioMascotaScreen(navController)
        }
    }
}