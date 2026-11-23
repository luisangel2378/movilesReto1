package es.elorrieta.app.ProyectoMoviles.room.dao

import androidx.room.Query
import es.elorrieta.app.ProyectoMoviles.room.entity.Client

interface ClienteDao {

    @Query("select mail, pass from Client where mail = :mail and pass = :pass")
    fun login(mail: String, pass: String): Client?


    @Query("select * from Client where mail = :mail")
    fun existeCliente(mail: String): Client?

    @Query("insert into Client (firstName, lastName, birth, mail, pass, img) values (:firstName, :lastName, :birth, :mail, :pass, :img)")
    fun register(firstName: String, lastName: String, birth: String, mail: String, pass: String, img: String)
}
