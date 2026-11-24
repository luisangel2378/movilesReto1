package es.elorrieta.app.ProyectoMoviles.room.entity

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "Workout")
data class Workout(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var name: String,
    var level: Int,
    var video: String? = null,
    @Ignore
    var lstEjercicos: List<Ejercicio> = emptyList()
)
