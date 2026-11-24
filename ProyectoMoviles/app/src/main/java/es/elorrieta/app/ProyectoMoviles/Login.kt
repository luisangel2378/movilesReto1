package es.elorrieta.app.ProyectoMoviles

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import es.elorrieta.app.ProyectoMoviles.room.entity.Client
import es.elorrieta.app.ProyectoMoviles.room.roomDatabase.RoomDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

//        val db = Room.databaseBuilder(
//            applicationContext,
//            RoomDB::class.java,
//            "GimnasioDB"
//        ).build()
//
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//
//        // Referenciamos los campos y el botón (cambia btnLogin por el ID de tu XML)
//        val etEmail = findViewById<EditText>(R.id.etvEmail)
//        val etPassword = findViewById<EditText>(R.id.etvPassword)
//        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegist = findViewById<Button>(R.id.btnRegist)
//
//        btnLogin.setOnClickListener {
//            val email = etEmail.text.toString().trim()
//            val password = etPassword.text.toString().trim()
//
//            lifecycleScope.launch {
//                val cliente: Client? = withContext(Dispatchers.IO) {
//                    db.getClienteDao().login(email, password)
//                }
//
//                if (cliente != null) {
//                    val intent = Intent(this@Login, MainActivity::class.java).apply {
//                        putExtra("Tipo cliente", cliente.typeUser)
//                        putExtra("Id cliente", cliente.id)
//                    }
//                    startActivity(intent)
//                    finish()
//                } else {
//                    Toast.makeText(this@Login, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
//                }
//            }
//        }

        btnRegist.setOnClickListener {
            val intent = Intent(this, Registro::class.java)
            startActivity(intent)
            finish()
        }
    }
}