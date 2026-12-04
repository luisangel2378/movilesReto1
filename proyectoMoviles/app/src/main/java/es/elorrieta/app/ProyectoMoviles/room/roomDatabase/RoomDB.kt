package es.elorrieta.app.proyectoMoviles.room.roomDatabase

import android.content.Context
import es.elorrieta.app.proyectoMoviles.room.entity.Ejercicio
import es.elorrieta.app.proyectoMoviles.room.entity.Workout
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import es.elorrieta.app.proyectoMoviles.room.dao.ClienteDao
import es.elorrieta.app.proyectoMoviles.room.dao.EjercicioDao
import es.elorrieta.app.proyectoMoviles.room.dao.EjercicioHechoDao
import es.elorrieta.app.proyectoMoviles.room.dao.WorkoutDao
import es.elorrieta.app.proyectoMoviles.room.dao.WorkoutHechoDao
import es.elorrieta.app.proyectoMoviles.room.entity.Client
import es.elorrieta.app.proyectoMoviles.room.entity.EjercicioHecho
import es.elorrieta.app.proyectoMoviles.room.entity.WorkoutHecho


@Database (entities = [Client::class, Ejercicio::class, Workout::class, WorkoutHecho::class, EjercicioHecho::class], version = 5)
abstract class RoomDB : RoomDatabase(){
    companion object{

        private var instance: RoomDB? = null

        private val LOCK = Any()

        operator fun invoke (context: Context) = instance?: synchronized(LOCK){
            instance?:buildDatabase (context).also {instance = it}
        }
        private fun buildDatabase(context: Context) = Room.databaseBuilder(context,
            RoomDB::class.java, "GimnasioDB")
            .fallbackToDestructiveMigration(true)
            .build()
    }

    abstract fun getClienteDao () : ClienteDao
    abstract fun getEjercicioDao () : EjercicioDao
    abstract fun getWorkoutDao () : WorkoutDao
    abstract fun getWorkoutHechoDao () : WorkoutHechoDao
    abstract fun getEjercicioHechoDao () : EjercicioHechoDao
}