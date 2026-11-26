package es.elorrieta.app.ProyectoMoviles

import android.app.Application
import es.elorrieta.app.ProyectoMoviles.room.entity.Client

class AppSession : Application() {
    var usuActual: Client? = null
}