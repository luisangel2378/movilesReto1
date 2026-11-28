package es.elorrieta.app.ProyectoMoviles.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import es.elorrieta.app.ProyectoMoviles.room.entity.Client
import es.elorrieta.app.ProyectoMoviles.room.entity.Ejercicio

@Dao
interface ClienteDao {

    @Query("select * from Client where mail = :mail and pass = :pass")
    fun login(mail: String, pass: String): Client?


    @Query("select * from Client where mail = :mail")
    fun existeCliente(mail: String): Client?

    @Query("insert into Client (firstName, lastName, birth, mail, pass, img, typeUser, theme, idiom, lvl) values (:firstName, :lastName, :birth, :mail, :pass, :img, :typeUser, :theme, :idiom, :lvl)")
    fun register(firstName: String, lastName: String, birth: String, mail: String, pass: String, img: String, typeUser: String, theme: String, idiom: String, lvl: Int)

    @Update
    fun updateCliente(cliente: Client)

    @Insert
    suspend fun insertClientes(lstCliente: List<Client>)

    @Query("SELECT COUNT(*) FROM Client")
    suspend fun getClientCount(): Int

    @Query("UPDATE Client SET theme = :theme, idiom = :idiom WHERE id = :id")
    suspend fun updateThemeIdiom(id: Int, theme: String, idiom: String)

    @Query("UPDATE Client SET theme = :theme WHERE id = :id")
    suspend fun updateTheme(id: Int, theme: String)

    @Query("UPDATE Client SET idiom = :idiom WHERE id = :id")
    suspend fun updateIdiom(id: Int, idiom: String)


    @Query("UPDATE Client SET " +
            "firstName = COALESCE(:firstName, firstName)," +
            "lastName = COALESCE(:lastName, lastName), " +
            "birth = COALESCE(:birth, birth), " +
            "mail = COALESCE(:mail, mail), " +
            "pass = COALESCE(:pass, pass), " +
            "img = COALESCE(:img, img), " +
            "theme = COALESCE(:theme, theme)," +
            " idiom = COALESCE(:idiom, idiom), " +
            "lvl = COALESCE (:lvl, lvl)" +
                "WHERE id = :id")
    suspend fun updateProfile(id: Int, firstName : String, lastName: String, birth: String, pass: String, mail: String, img : String, theme: String, idiom: String, lvl: Int)


    @Query("UPDATE Client SET lvl = :lvl WHERE id = :id")
    suspend fun  updateLvl(lvl: Int, id: Int)
}
