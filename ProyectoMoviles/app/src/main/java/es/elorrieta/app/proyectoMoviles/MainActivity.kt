package es.elorrieta.app.ProyectoMoviles

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import es.elorrieta.app.ProyectoMoviles.room.roomDatabase.RoomDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
<<<<<<< HEAD

        val db = RoomDB(applicationContext)
=======
        val db = RoomDB(this)
>>>>>>> main
        lifecycleScope.launch(Dispatchers.IO) {
            val mail = "j@mail.com"
<<<<<<< HEAD
            if (db.getClienteDao().existeCliente(mail) == null) {
                db.getClienteDao().register(
                    firstName = "Juan",
                    lastName = "Pérez",
                    birth = "2000-01-01",
                    mail = mail,
                    pass = "123",
                    img = "url",
                    typeUser = "cliente"
                )
            }
=======
            val pass = "123"
            val img = "url"
            val type = "cliente"

            db.getClienteDao().register(firstName, lastName, birth, mail, pass, img, type)
>>>>>>> main
        }

        // La animacion guapa de la intro va aqui, para que sepan
        val bg = findViewById<ImageView>(R.id.ivBackgroundLogo)

        bg.animate()
            .scaleX(.3f)
            .scaleY(.3f)
            .setDuration(2000L)
            .withEndAction {
                val intent = Intent(this, Login::class.java)
                startActivity(intent)
                finish()
            }
            .start()
    }
}