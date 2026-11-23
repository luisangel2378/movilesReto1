package es.elorrieta.app.proyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Query

@Dao
interface WorkoutHechoDao {

    @Query("insert into WorkoutHecho (clientId, workoutId) values (:clientId, :workoutId)")
    fun guardarWorkoutHecho(clientId: Int, workoutId: Int)
}