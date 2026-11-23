package es.elorrieta.app.ProyectoMoviles

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.btnLogin).setOnClickListener{
            /* comprobar credenciales e iniciar sesión*/
            /* comprobar también si el botón del remeber mi está pulsado*/

            val intent = Intent(this, Workouts::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnRegist).setOnClickListener {

            val intent = Intent(this, Registro::class.java)
            startActivity(intent)
        }


    }
}