package es.elorrieta.app.ProyectoMoviles.room.dao

import androidx.room.Embedded
import androidx.room.Relation
import es.elorrieta.app.ProyectoMoviles.room.entity.Ejercicio
import es.elorrieta.app.ProyectoMoviles.room.entity.Workout

data class relacionWorkoutEjercicio(

    @Embedded
    val workout: Workout,
    @Relation(
        parentColumn = "id",
        entityColumn = "wID"
    )
    val ejercicos:List<Ejercicio>
)
