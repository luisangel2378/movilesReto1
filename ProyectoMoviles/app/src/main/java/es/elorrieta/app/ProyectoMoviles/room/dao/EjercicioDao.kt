package es.elorrieta.app.ProyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import es.elorrieta.app.ProyectoMoviles.room.entity.Ejercicio

@Dao
interface EjercicioDao {

    @Query("select * from Ejercicio")
    fun getAll(): List<Ejercicio>

    @Query("select * from Ejercicio where name = :name ")
    fun getAllID(name: String): List<Ejercicio>

    @Insert
    fun registrarEjercicio(ejercicio: Ejercicio)

    @Query("delete from Ejercicio where id = :id")
    fun deleteEjercicioID(id: Int)

    @Update
    fun updateEjercicio(ejercicio: Ejercicio)
}
