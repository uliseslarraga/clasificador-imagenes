package com.example.appclasificacionimagenes.ui.historial

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PantallaHistorial(
    viewModel: HistorialViewModel = viewModel(factory = HistorialViewModel.Factory)
) {
    val lista by viewModel.historial.collectAsStateWithLifecycle()
    val formato = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()) }

    if (lista.isEmpty()) {
        Text("Aún no hay diagnósticos", Modifier.padding(16.dp))
    } else {
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            items(lista, key = { it.id }) { d ->
                Row(
                    Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val mini = remember(d.rutaImagen) { d.rutaImagen?.let { BitmapFactory.decodeFile(it) } }
                    if (mini != null) {
                        Image(bitmap = mini.asImageBitmap(), contentDescription = null, modifier = Modifier.size(64.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(if (d.concluyente) d.clase else "No concluyente (${d.clase})")
                        Text("${"%.1f".format(d.confianza * 100)}% · ${d.parcela}")
                        Text(formato.format(Date(d.fecha)))
                    }
                }
                HorizontalDivider()
            }
        }
    }
}