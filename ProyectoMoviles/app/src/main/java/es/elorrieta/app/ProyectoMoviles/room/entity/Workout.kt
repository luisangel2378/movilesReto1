package es.elorrieta.app.ProyectoMoviles.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Workout")
data class Workout(
    @PrimaryKey(autoGenerate = true)
    var id: Int,
    var name: String,
    var level: Int,
    var video: String? = null,
    var lstEjercicos: List<Ejercicio>
)
