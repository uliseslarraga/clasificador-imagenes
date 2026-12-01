package com.example.appclasificacionimagenes.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DiagnosticoDao {
    @Insert
    suspend fun insertar(d: Diagnostico): Long

    @Query("SELECT * FROM diagnostico ORDER BY fecha DESC")
    fun todos(): Flow<List<Diagnostico>>

    @Query("SELECT * FROM diagnostico WHERE enviado = 0 ORDER BY fecha ASC")
    suspend fun pendientes(): List<Diagnostico>

    @Query("UPDATE diagnostico SET enviado = 1 WHERE id = :id")
    suspend fun marcarEnviado(id: Long)

    @Delete
    suspend fun borrar(d: Diagnostico)
}