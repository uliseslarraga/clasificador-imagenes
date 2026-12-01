package com.example.appclasificacionimagenes.ui.clasificador

import android.graphics.Bitmap

data class ClasificadorUiState(
    val parcela: String = "",
    val foto: Bitmap? = null,
    val mensaje: String = "Elige una foto",
    val clasificando: Boolean = false
)