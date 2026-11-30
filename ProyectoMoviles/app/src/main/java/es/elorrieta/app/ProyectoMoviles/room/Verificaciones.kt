package es.elorrieta.app.ProyectoMoviles.room

class Verificaciones {

    fun verText(cadena: String):Boolean{
        var valid = true
       if(!cadena.matches(Regex("^[\\p{L} ]+$"))){
           valid = false
       }
        return valid
    }

    fun verFecha(){

    }
}