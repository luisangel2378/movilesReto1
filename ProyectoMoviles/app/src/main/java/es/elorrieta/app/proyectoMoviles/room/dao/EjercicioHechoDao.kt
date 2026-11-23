package es.elorrieta.app.proyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Query

@Dao
interface EjercicioHechoDao {

    @Query("insert into EjercicioHecho (clientId, ejercicioId) values (:clienteId, :ejercicioId)")
    fun guardarEjerHecho( clienteId: Int, ejercicioId: Int)


}