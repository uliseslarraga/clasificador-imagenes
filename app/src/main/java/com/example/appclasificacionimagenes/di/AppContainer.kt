package com.example.appclasificacionimagenes.di

import android.content.Context
import com.example.appclasificacionimagenes.data.local.BaseDatos
import com.example.appclasificacionimagenes.data.repository.DiagnosticoRepository
import com.example.appclasificacionimagenes.ml.Clasificador
import com.example.appclasificacionimagenes.ml.ConfigModelo

class AppContainer(private val context: Context) {
    private val baseDatos by lazy { BaseDatos.obtener(context) }

    val clasificador: Clasificador by lazy {
        Clasificador(context, ConfigModelo.cargar(context)).also { it.iniciar() }
    }

    val repositorio: DiagnosticoRepository by lazy {
        DiagnosticoRepository(context, baseDatos.diagnosticoDao())
    }
}