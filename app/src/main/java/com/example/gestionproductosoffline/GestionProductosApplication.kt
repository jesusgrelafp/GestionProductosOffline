package com.example.gestionproductosoffline

import android.app.Application
import com.example.gestionproductosoffline.data.AppContainer
import com.example.gestionproductosoffline.data.DefaultAppContainer

/**
 * Clase Application: se crea una sola vez al arrancar la app.
 * Guarda el contenedor de dependencias para que el ViewModel pueda pedirle el repositorio.
 */
class GestionProductosApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
