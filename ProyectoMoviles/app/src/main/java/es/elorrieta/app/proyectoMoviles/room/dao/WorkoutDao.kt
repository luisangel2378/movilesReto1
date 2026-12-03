package es.elorrieta.app.ProyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import es.elorrieta.app.ProyectoMoviles.room.entity.Workout
import es.elorrieta.app.ProyectoMoviles.room.entity.WorkoutData

@Dao
interface WorkoutDao {
    @Query("select * from Workout")
    fun getAll () : List<Workout>


    @Query("select * from Workout order by level")
    fun getAllOrdered () : List<Workout>

    @Query("SELECT name, level, video FROM Workout where id = :id")
    suspend fun editarWorkout(id: Int): WorkoutData?
    @Query("select * from Workout where id= :id ")
    fun selectWorkout (id: Int) : List<Workout>

    @Query("insert into Workout (name, level, video ) values (:name, :level, :video)")
    suspend fun insertWorkout (name: String, level: Int, video:String): Long

    @Insert
    suspend fun insertWorkouts(workout: List<Workout>):List<Long>

    @Query("delete from Workout where id = :id")
    fun deleteWorkoutID(id: Int)

    @Query("Update Workout set name = :name, level = :level, video = :video where id = :id")
    fun updateWorkout(name: String, level: Int, video: String, id: Int)

    @Query("SELECT COUNT(*) FROM Workout")
    suspend fun getWorkoutCount(): Int

    @Query("DELETE FROM workout")
    suspend fun deleteAllWorkouts()

    @Query("SELECT id FROM Workout ORDER BY id ASC")
    suspend fun getWorkoutID(): List<Long>

    @Query("SELECT EXISTS(SELECT * FROM Workout WHERE name = :name AND level = :level)")
    suspend fun workoutExists(name: String, level: Int): Boolean


}