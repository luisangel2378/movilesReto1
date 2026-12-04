package es.elorrieta.app.proyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import es.elorrieta.app.proyectoMoviles.room.entity.EjercicioHecho

@Dao
interface EjercicioHechoDao {
    @Query("SELECT ejercicioID FROM EjercicioHecho WHERE clientId = :clientId")
    fun getIdsEjerciciosHechos(clientId: Int): List<Int>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insertar(ejercicioHecho: EjercicioHecho)

    @Query("DELETE FROM EjercicioHecho WHERE clientId = :clientId AND ejercicioID = :ejercicioId")
    fun borrar(clientId: Int, ejercicioId: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM EjercicioHecho WHERE clientId = :clientId AND ejercicioID = :ejercicioId)")
    fun estaCompletado(clientId: Int, ejercicioId: Int): Boolean
}