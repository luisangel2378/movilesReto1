package es.elorrieta.app.proyectoMoviles.room.dao

import androidx.room.Embedded
import androidx.room.Relation
import es.elorrieta.app.ProyectoMoviles.room.entity.Ejercicio
import es.elorrieta.app.ProyectoMoviles.room.entity.Workout


data class RelacionWorkoutEjercicio(

    @Embedded
    val workout: Workout,
    @Relation(
        parentColumn = "id",
        entityColumn = "wID"
    )
    val ejercicos:List<Ejercicio>
)
