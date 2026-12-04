package es.elorrieta.app.proyectoMoviles.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "Ejercicio",
        foreignKeys = [
            ForeignKey(
                entity = Workout::class,
                parentColumns = ["id"],
                childColumns = ["wID"],
                onDelete = ForeignKey.CASCADE,
                onUpdate = ForeignKey.CASCADE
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
