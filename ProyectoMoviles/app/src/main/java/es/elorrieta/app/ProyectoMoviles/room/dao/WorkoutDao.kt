package es.elorrieta.app.ProyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import es.elorrieta.app.ProyectoMoviles.room.entity.Workout

@Dao
interface WorkoutDao {
    @Query("select * from Workout")
    fun getAll() : List<Workout>

    @Query("select * from Workout order by level")
    fun getAllOrdered() : List<Workout>

    @Query("select * from Workout where id = :id")
    fun selectWorkout(id: Int) : List<Workout>

    @Insert
    fun insertWorkout(workout: Workout)

    @Query("delete from Workout where id = :id")
    fun deleteWorkoutID(id: Int)

    @Update
    fun updateWorkout(workout: Workout)
}
