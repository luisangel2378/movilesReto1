package es.elorrieta.app.proyectoMoviles

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import es.elorrieta.app.ProyectoMoviles.room.roomDatabase.RoomDB
import es.elorrieta.app.ProyectoMoviles.R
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

        val db = RoomDB(this)
        lifecycleScope.launch(Dispatchers.IO) {
            val firstName = "Juan"
            val lastName = "Pérez"
            val birth = "2000-01-01"
            val mail = "j@mail.com"
            val pass = "123"
            val img = "url"

            db.getClienteDao().register(firstName, lastName, birth, mail, pass, img)
        }

        val intent = Intent(this, Login::class.java)
        startActivity(intent)


        val db = RoomDB(this)
        lifecycleScope.launch(Dispatchers.IO) {
            val firstName = "Juan"
            val lastName = "Pérez"
            val birth = "2000-01-01"
            val mail = "j@mail.com"
            val pass = "123"
            val img = "url"

            db.getClienteDao().register(firstName, lastName, birth, mail, pass, img)
        }
    }


}