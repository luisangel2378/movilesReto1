package es.elorrieta.app.ProyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import es.elorrieta.app.ProyectoMoviles.room.entity.Ejercicio
import es.elorrieta.app.ProyectoMoviles.room.entity.EjercicioData
import es.elorrieta.app.ProyectoMoviles.room.entity.WorkoutData

@Dao
interface EjercicioDao {

    @Query("select * from Ejercicio")
    fun getAll(): List<Ejercicio>

    @Query("select * from Ejercicio where name = :name ")
    fun getAllID(name: String): List<Ejercicio>

    @Query("insert into Ejercicio (name, `desc`, time, wID) values (:name, :desc, :time, :wID)")
    fun registrarEjercicio(name: String, desc: String, time: Int, wID: Int)

    @Query("delete from Ejercicio where id = :id")
    fun deleteEjercicioID(id: Int)

    @Query("Update Ejercicio set name = :name, `desc` = :desc, time = :time where id = :wId")
    fun updateEjercicio(name: String, desc: String, time: Int, wId: Int)

    @Insert
    suspend fun insertEjercicios(ejercicios: List<Ejercicio>)

    @Query("SELECT COUNT(*) FROM Ejercicio")
    suspend fun getEjercicioCount(): Int

    @Query("SELECT * FROM Ejercicio WHERE wID = :workoutId ORDER BY id ASC")
    fun getEjerciciosPorWorkout(workoutId: Int): List<Ejercicio>

    @Query("SELECT name,`desc`, time FROM Ejercicio WHERE id = :id")
    suspend fun getEjercicioById(id: Int): EjercicioData?

    @Query("select * from Ejercicio WHERE id = :id")
    fun ejerExists(id: Int): Boolean



}
