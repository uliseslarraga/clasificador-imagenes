package com.example.appclasificacionimagenes.ui.clasificador

import android.graphics.BitmapFactory
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PantallaClasificador(
    viewModel: ClasificadorViewModel = viewModel(factory = ClasificadorViewModel.Factory)
) {
    val context = LocalContext.current
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    val selector = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        val bmp = context.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it) }
        if (bmp != null) viewModel.clasificar(bmp)
    }

    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = estado.parcela,
            onValueChange = viewModel::cambiarParcela,
            label = { Text("Parcela") },
            singleLine = true
        )
        Button(
            enabled = !estado.clasificando,
            onClick = {
                selector.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            }
        ) { Text("Elegir foto") }
        estado.foto?.let {
            Image(bitmap = it.asImageBitmap(), contentDescription = null, modifier = Modifier.height(300.dp))
        }
        Text(estado.mensaje)
    }
}