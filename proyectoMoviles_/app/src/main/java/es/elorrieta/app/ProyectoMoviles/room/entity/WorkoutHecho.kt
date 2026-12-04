package es.elorrieta.app.proyectoMoviles.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey


@Entity (
    tableName = "WorkoutHecho",
    foreignKeys = [
        ForeignKey(entity = Client::class,
            parentColumns = ["id"],
            childColumns = ["clientId"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE),
        ForeignKey(entity = Workout::class,
            parentColumns = ["id"],
            childColumns = ["workoutId"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE)
    ]
)
data class WorkoutHecho(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var clientId: Int,
    var workoutId: Int
)
