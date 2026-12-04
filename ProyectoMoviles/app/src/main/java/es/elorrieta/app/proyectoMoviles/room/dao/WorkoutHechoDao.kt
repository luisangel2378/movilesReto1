package es.elorrieta.app.proyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import es.elorrieta.app.proyectoMoviles.room.entity.WorkoutHecho

@Dao
interface WorkoutHechoDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insertar(workoutHecho: WorkoutHecho)

    @Query("DELETE FROM WorkoutHecho WHERE clientId = :clientId AND workoutId = :workoutId")
    fun borrar(clientId: Int, workoutId: Int)

}