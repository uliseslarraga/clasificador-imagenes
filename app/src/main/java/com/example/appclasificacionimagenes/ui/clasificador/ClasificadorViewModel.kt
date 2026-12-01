package com.example.appclasificacionimagenes.ui.clasificador

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.appclasificacionimagenes.ClasificadorApp
import com.example.appclasificacionimagenes.data.repository.DiagnosticoRepository
import com.example.appclasificacionimagenes.ml.Clasificador
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ClasificadorViewModel(
    private val clasificador: Clasificador,
    private val repositorio: DiagnosticoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ClasificadorUiState())
    val uiState: StateFlow<ClasificadorUiState> = _uiState.asStateFlow()

    fun cambiarParcela(texto: String) {
        _uiState.update { it.copy(parcela = texto) }
    }

    fun clasificar(foto: Bitmap) {
        _uiState.update { it.copy(foto = foto, mensaje = "Clasificando...", clasificando = true) }
        viewModelScope.launch {
            try {
                val r = withContext(Dispatchers.Default) { clasificador.clasificar(foto) }
                val mensaje = if (r.concluyente)
                    "${r.clase} (${"%.1f".format(r.confianza * 100)}%)"
                else "No concluyente"
                _uiState.update { it.copy(mensaje = mensaje, clasificando = false) }
                repositorio.registrar(foto, r, _uiState.value.parcela.ifBlank { "Sin parcela" })
            } catch (e: Exception) {
                _uiState.update { it.copy(mensaje = "Error: ${e.message}", clasificando = false) }
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as ClasificadorApp
                ClasificadorViewModel(app.container.clasificador, app.container.repositorio)
            }
        }
    }
}