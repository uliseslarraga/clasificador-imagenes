package com.example.appclasificacionimagenes.data.repository

import android.content.Context
import android.graphics.Bitmap
import com.example.appclasificacionimagenes.data.local.Diagnostico
import com.example.appclasificacionimagenes.data.local.DiagnosticoDao
import com.example.appclasificacionimagenes.data.storage.Fotos
import com.example.appclasificacionimagenes.ml.Resultado
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class DiagnosticoRepository(
    private val context: Context,
    private val dao: DiagnosticoDao
) {
    val historial: Flow<List<Diagnostico>> = dao.todos()

    suspend fun registrar(foto: Bitmap, resultado: Resultado, parcela: String): Long =
        withContext(Dispatchers.IO) {
            val ruta = Fotos.guardarMiniatura(context, foto)
            dao.insertar(
                Diagnostico(
                    fecha = System.currentTimeMillis(),
                    parcela = parcela,
                    clase = resultado.clase,
                    confianza = resultado.confianza,
                    concluyente = resultado.concluyente,
                    tiempoMs = resultado.tiempoMs,
                    rutaImagen = ruta
                )
            )
        }

    // Los usará el paso 8 (envío a la niebla)
    suspend fun pendientes() = dao.pendientes()
    suspend fun marcarEnviado(id: Long) = dao.marcarEnviado(id)
}