package com.example.appclasificacionimagenes.data.storage

import android.content.Context
import android.graphics.Bitmap
import java.io.File
import java.io.FileOutputStream

object Fotos {
    fun guardarMiniatura(context: Context, bitmap: Bitmap, ladoMax: Int = 400): String {
        val escala = minOf(1f, ladoMax.toFloat() / maxOf(bitmap.width, bitmap.height))
        val ancho = (bitmap.width * escala).toInt().coerceAtLeast(1)
        val alto = (bitmap.height * escala).toInt().coerceAtLeast(1)
        val mini = Bitmap.createScaledBitmap(bitmap, ancho, alto, true)

        val carpeta = File(context.filesDir, "fotos").apply { mkdirs() }
        val archivo = File(carpeta, "foto_${System.currentTimeMillis()}.jpg")
        FileOutputStream(archivo).use { mini.compress(Bitmap.CompressFormat.JPEG, 85, it) }
        return archivo.absolutePath
    }

    fun borrar(ruta: String?) {
        if (ruta != null) File(ruta).delete()
    }
}