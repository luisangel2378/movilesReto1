package es.elorrieta.app.proyectoMoviles.utilities

import android.app.Application
import androidx.room.Room
import es.elorrieta.app.proyectoMoviles.R
import es.elorrieta.app.proyectoMoviles.room.entity.Client
import es.elorrieta.app.proyectoMoviles.room.roomDatabase.RoomDB

val db: RoomDB
    get() = AppSession.instance.db

class AppSession : Application() {
    var usuActual: Client? = null
    val db: RoomDB by lazy {
        Room.databaseBuilder(
            applicationContext,
            RoomDB::class.java,
            getString(R.string.gimnasiodb)
        ).build()
    }
    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    companion object {
        lateinit var instance: AppSession
            private set
    }
}