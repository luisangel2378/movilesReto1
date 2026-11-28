package es.elorrieta.app.ProyectoMoviles.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Client")
data class Client(
    @PrimaryKey (autoGenerate = true)
    var id: Int = 0,
    var firstName: String,
    var lastName: String,
    var birth: String,
    var mail: String,
    var pass: String,
    var img: String,
    var typeUser: String,
    var theme: String,
    var idiom : String,
    var lvl : Int


)
