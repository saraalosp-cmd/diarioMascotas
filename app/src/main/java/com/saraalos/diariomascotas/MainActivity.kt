package com.saraalos.diariomascotas

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.saraalos.diariomascotas.data.DbHelper
import com.saraalos.diariomascotas.ui.navigation.Navigation
import com.saraalos.diariomascotas.ui.theme.DiarioMascotasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiarioMascotasTheme {
                Navigation()
            }
        }
    }
}