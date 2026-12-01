package com.example.appclasificacionimagenes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.appclasificacionimagenes.ui.theme.AppClasificacionImagenesTheme
import com.example.appclasificacionimagenes.ui.navegacion.Navegacion

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppClasificacionImagenesTheme { Navegacion() }
        }
    }
}