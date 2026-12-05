package io.github.el_ermitanho.elcarro.app

import android.app.Application
import io.github.el_ermitanho.elcarro.app.red.Http
import java.io.File
import org.osmdroid.config.Configuration

class CarroApp : Application() {
    override fun onCreate() {
        // Antes que nada: traer los datos de la app vieja si migrar-apps.bat los dejó listos.
        Migracion.importar(this)
        super.onCreate()
        // Mapa de OpenStreetMap: identificar la app y guardar los mosaicos en la caché propia
        // (no hace falta permiso de almacenamiento).
        Configuration.getInstance().apply {
            userAgentValue = Http.AGENTE
            osmdroidBasePath = File(filesDir, "osmdroid")
            osmdroidTileCache = File(cacheDir, "osmdroid-tiles")
        }
    }
}
