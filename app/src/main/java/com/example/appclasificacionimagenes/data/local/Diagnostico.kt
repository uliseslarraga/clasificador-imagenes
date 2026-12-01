package com.example.appclasificacionimagenes.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "diagnostico")
data class Diagnostico(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val fecha: Long,
    val parcela: String,
    val clase: String,
    val confianza: Float,
    val concluyente: Boolean,
    val tiempoMs: Double,
    val rutaImagen: String?,
    val enviado: Boolean = false
)