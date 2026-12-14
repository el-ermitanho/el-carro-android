package io.github.el_ermitanho.elcarro.app

import android.app.Application
import io.github.el_ermitanho.elcarro.app.red.Http
import java.io.File
import org.osmdroid.config.Configuration

class CarroApp : Application() {
    override fun onCreate() {
        // La migración desde la app vieja ya terminó (auditoría del 6 dic): se borra la copia que pudo quedar
        // en el almacenamiento externo, que en Android 8-10 otras apps podían leer o reemplazar.
        runCatching { java.io.File(getExternalFilesDir(null), "migracion").takeIf { it.exists() }?.deleteRecursively() }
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
