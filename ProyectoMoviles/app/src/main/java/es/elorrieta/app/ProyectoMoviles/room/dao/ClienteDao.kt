package es.elorrieta.app.ProyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import es.elorrieta.app.ProyectoMoviles.room.entity.Client

@Dao
interface ClienteDao {
    @Query("select * from Client")
    fun getAll(): List<Client>

    @Insert
    fun insertClient(client: Client)
}
