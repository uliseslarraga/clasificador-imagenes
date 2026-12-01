package com.example.appclasificacionimagenes.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Diagnostico::class], version = 1, exportSchema = false)
abstract class BaseDatos : RoomDatabase() {
    abstract fun diagnosticoDao(): DiagnosticoDao

    companion object {
        @Volatile private var instancia: BaseDatos? = null

        fun obtener(context: Context): BaseDatos =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext, BaseDatos::class.java, "clasificador.db"
                ).build().also { instancia = it }
            }
    }
}