package es.elorrieta.app.ProyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Query
import es.elorrieta.app.ProyectoMoviles.room.entity.Client

@Dao
interface ClienteDao {

    @Query("SELECT * FROM Client WHERE mail = :mail AND pass = :pass")
    fun login(mail: String, pass: String): Client?

    @Query("SELECT * FROM Client WHERE mail = :mail")
    fun existeCliente(mail: String): Client?

    @Query("INSERT INTO Client (firstName, lastName, birth, mail, pass, img, typeUser) VALUES (:firstName, :lastName, :birth, :mail, :pass, :img, :typeUser)")
    fun register(firstName: String, lastName: String, birth: String, mail: String, pass: String, img: String, typeUser: String = "cliente")
}
