package es.elorrieta.app.ProyectoMoviles.room.entity

import androidx.room.Embedded
import androidx.room.Relation

data class relacionWorkoutEjercicio(

    @Embedded
    val workout: Workout,
    @Relation(
        parentColumn = "id",
        entityColumn = "wID"
    )
    val ejercicos:List<Ejercicio>
)