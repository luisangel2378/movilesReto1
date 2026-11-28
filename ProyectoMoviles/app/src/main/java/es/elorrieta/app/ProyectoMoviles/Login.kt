package es.elorrieta.app.ProyectoMoviles

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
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
    @SuppressLint("UseKtx")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = Room.databaseBuilder(
            applicationContext,
            RoomDB::class.java,
            "GimnasioDB"
        ).build()

        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etEmail = findViewById<EditText>(R.id.etvEmail)
        val etPassword = findViewById<EditText>(R.id.etvPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegist = findViewById<Button>(R.id.btnRegist)
        val cbRecordar = findViewById<CheckBox>(R.id.checkBox)


        val prefsRemember = getSharedPreferences("RememberMePrefs", MODE_PRIVATE)
        val recordarActivo = prefsRemember.getBoolean("recordar", false)

        if (recordarActivo) {
            cbRecordar.isChecked = true
            etEmail.setText(prefsRemember.getString("saved_email", ""))
            etPassword.setText(prefsRemember.getString("saved_pass", ""))
        }

        cbRecordar.setOnCheckedChangeListener { _, isChecked ->
            if (!isChecked) {
                etEmail.setText("")
                etPassword.setText("")
                prefsRemember.edit().clear().apply()
            }
        }

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            lifecycleScope.launch {
                val cliente: Client? = withContext(Dispatchers.IO) {
                    db.getClienteDao().login(email, password)
                }

                if (cliente != null) {
                    val prefs = getSharedPreferences("SesionUsuario", MODE_PRIVATE)
                    prefs.edit().putString("email", email).apply()

                    if (cbRecordar.isChecked) {
                        prefsRemember.edit()
                            .putBoolean("recordar", true)
                            .putString("saved_email", email)
                            .putString("saved_pass", password)
                            .apply()
                    } else {
                        prefsRemember.edit().clear().apply()
                    }

                    // Aqui esta lo que guarda el ID usuario en memoria
                    val appSes = application as AppSession
                    appSes.usuActual = cliente
                    // ------------------------------------------------
                    AppCompatDelegate.setDefaultNightMode(
                        if (cliente.theme.equals("oscuro")) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
                    )
                    if (cliente.typeUser.equals("client")){
                        val intent = Intent(this@Login, Workouts::class.java).apply {
                            putExtra("Id cliente", cliente.id)
                        }
                        startActivity(intent)
                        finish()

                    }else if (cliente.typeUser.equals("admin")){
                        val intent = Intent(this@Login, Workouts::class.java).apply {
                            putExtra("Id cliente", cliente.id)
                        }
                        startActivity(intent)
                        finish()
                    }
                } else {
                    Toast.makeText(this@Login,
                        getString(R.string.usuario_o_contrase_a_incorrectos), Toast.LENGTH_SHORT).show()
                }
            }
        }
        btnRegist.setOnClickListener {
            val intent = Intent(this, Registro::class.java)
            startActivity(intent)
        }
    }
}