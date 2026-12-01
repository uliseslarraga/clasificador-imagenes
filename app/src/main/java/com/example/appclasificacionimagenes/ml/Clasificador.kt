package com.example.appclasificacionimagenes.ml

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.util.Log
import com.google.ai.edge.litert.Accelerator
import com.google.ai.edge.litert.CompiledModel

data class Resultado(
    val clase: String,
    val confianza: Float,
    val concluyente: Boolean,
    val tiempoMs: Double
)

class Clasificador(private val context: Context, val config: ConfigModelo) {
    private var modelo: CompiledModel? = null

    fun iniciar(acelerador: Accelerator = Accelerator.CPU) {
        modelo?.close()
        modelo = CompiledModel.create(
            context.assets, config.archivoModelo,
            CompiledModel.Options(acelerador), null
        )
    }

    fun clasificar(bitmap: Bitmap): Resultado {
        val m = modelo ?: error("Llama a iniciar() primero")
        val inicio = System.nanoTime()

        val entrada = preprocesar(bitmap)
        val inBuf = m.createInputBuffers()
        val outBuf = m.createOutputBuffers()
        inBuf[0].writeFloat(entrada)
        m.run(inBuf, outBuf)
        val salida = outBuf[0].readFloat()
        inBuf.forEach { it.close() }
        outBuf.forEach { it.close() }

        val ms = (System.nanoTime() - inicio) / 1_000_000.0
        val mejor = salida.indices.maxByOrNull { salida[it] } ?: 0
        val confianza = salida[mejor]
        Log.d("TIEMPO", "Clasificación: $ms ms")

        return Resultado(
            clase = config.clases.getOrElse(mejor) { "clase $mejor" },
            confianza = confianza,
            concluyente = confianza >= config.umbral,
            tiempoMs = ms
        )
    }

    private fun preprocesar(original: Bitmap): FloatArray {
        val t = config.tamImagen
        val copia = original.copy(Bitmap.Config.ARGB_8888, true)
        val img = Bitmap.createScaledBitmap(copia, t, t, true)
        val pixeles = IntArray(t * t)
        img.getPixels(pixeles, 0, t, 0, 0, t, t)
        val salida = FloatArray(t * t * 3)
        for (i in pixeles.indices) {
            val p = pixeles[i]
            salida[i * 3]     = (Color.red(p)   - config.media) / config.desviacion
            salida[i * 3 + 1] = (Color.green(p) - config.media) / config.desviacion
            salida[i * 3 + 2] = (Color.blue(p)  - config.media) / config.desviacion
        }
        return salida
    }

    fun cerrar() { modelo?.close(); modelo = null }
}