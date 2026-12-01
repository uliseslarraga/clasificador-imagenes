package com.example.appclasificacionimagenes.ui.historial

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.appclasificacionimagenes.ClasificadorApp
import com.example.appclasificacionimagenes.data.local.Diagnostico
import com.example.appclasificacionimagenes.data.repository.DiagnosticoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class HistorialViewModel(repositorio: DiagnosticoRepository) : ViewModel() {

    val historial: StateFlow<List<Diagnostico>> = repositorio.historial
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as ClasificadorApp
                HistorialViewModel(app.container.repositorio)
            }
        }
    }
}