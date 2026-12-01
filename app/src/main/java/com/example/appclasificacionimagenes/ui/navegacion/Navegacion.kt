package com.example.appclasificacionimagenes.ui.navegacion

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.appclasificacionimagenes.ui.clasificador.PantallaClasificador
import com.example.appclasificacionimagenes.ui.historial.PantallaHistorial

@Composable
fun Navegacion() {
    var pestana by rememberSaveable { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = pestana == 0, onClick = { pestana = 0 },
                    icon = {}, label = { Text("Clasificar") })
                NavigationBarItem(selected = pestana == 1, onClick = { pestana = 1 },
                    icon = {}, label = { Text("Historial") })
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            if (pestana == 0) PantallaClasificador() else PantallaHistorial()
        }
    }
}