package es.elorrieta.app.proyectoMoviles.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Workout")
data class Workout(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var name: String,
    var level: Int,
    var video: String? = null
)
