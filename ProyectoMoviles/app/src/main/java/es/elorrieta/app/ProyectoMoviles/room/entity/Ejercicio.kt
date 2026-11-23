package es.elorrieta.app.ProyectoMoviles.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "Ejercicio",
        foreignKeys = [
            ForeignKey(
                entity = Workout::class,       // ← entidad padre
                parentColumns = ["id"],        // ← PK del Workout
                childColumns = ["wID"],        // ← FK en Ejercicio
                onDelete = ForeignKey.CASCADE,
                onUpdate = ForeignKey.CASCADE  // ← qué hacer si borras el Workout
            )
        ]
    )
data class Ejercicio(
    @PrimaryKey (autoGenerate = true)
    var id: Int = 0,
    var name: String,
    var desc: String,
    var time: Int,
    var wID: Int
)
