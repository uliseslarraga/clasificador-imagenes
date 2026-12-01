package com.example.appclasificacionimagenes


import android.app.Application
import com.example.appclasificacionimagenes.di.AppContainer

class ClasificadorApp : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}