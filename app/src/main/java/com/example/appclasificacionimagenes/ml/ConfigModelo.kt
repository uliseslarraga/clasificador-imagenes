package com.example.appclasificacionimagenes.ml

import android.content.Context
import org.json.JSONObject

data class ConfigModelo(
    val archivoModelo: String,
    val clases: List<String>,
    val tamImagen: Int,
    val media: Float,
    val desviacion: Float,
    val umbral: Float
) {
    companion object {
        fun cargar(context: Context, archivo: String = "config.json"): ConfigModelo {
            val texto = context.assets.open(archivo).bufferedReader().use { it.readText() }
            val json = JSONObject(texto)
            val arr = json.getJSONArray("clases")
            return ConfigModelo(
                archivoModelo = json.getString("modelo"),
                clases = List(arr.length()) { arr.getString(it) },
                tamImagen = json.getInt("tam_imagen"),
                media = json.getDouble("media").toFloat(),
                desviacion = json.getDouble("desviacion").toFloat(),
                umbral = json.getDouble("umbral").toFloat()
            )
        }
    }
}
