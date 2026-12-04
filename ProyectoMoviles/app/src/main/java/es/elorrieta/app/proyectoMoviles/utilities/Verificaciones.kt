package es.elorrieta.app.proyectoMoviles.utilities

import android.util.Patterns

class Verificaciones {

    fun verText(cadena: String):Boolean{
        var valid = true
        if(!cadena.matches(Regex("^[\\p{L} ]+$"))){
            valid = false
        }
        return valid
    }

    fun verFecha(date: String):Boolean{
        val regex = Regex("""^\d{4}/(0[1-9]|1[0-2])/(0[1-9]|[12]\d|3[01])$""")
        return regex.matches(date)
    }

    fun verMail(mail:String):Boolean{
        return mail.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(mail).matches()

    }
}