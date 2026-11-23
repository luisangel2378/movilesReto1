package es.elorrieta.app.ProyectoMoviles.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey


@Entity (
    tableName = "WorkoutHecho",
    foreignKeys = [
        ForeignKey(entity = Client::class,
            parentColumns = ["id"],
            childColumns = ["clientID"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE),
        ForeignKey(entity = Workout::class,
            parentColumns = ["id"],
            childColumns = ["workoutID"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE)
    ]
)
data class WorkoutHecho(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    @ColumnInfo(name = "clientID")
    var clientId: Int = 0,
    @ColumnInfo(name = "workoutID")
    var workoutId: Int = 0
)
