package es.elorrieta.app.ProyectoMoviles.activities

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import es.elorrieta.app.ProyectoMoviles.R
import es.elorrieta.app.ProyectoMoviles.utilities.AppSession
import kotlinx.coroutines.launch

class CRUDEjercicios : AppCompatActivity() {
    private var idWorkout = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_crud_ejercicios)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val appSes = application as AppSession
        val db = appSes.db
        idWorkout = intent.getIntExtra("idWorkout", 0)
        val accion = intent.getStringExtra("accion")
        if (accion == "insert") {
            findViewById<Button>(R.id.btnGuardarEjercicio).visibility = View.VISIBLE
            findViewById<Button>(R.id.btnModificarEjer).visibility = View.GONE
        }else if (accion == "update"){
            findViewById<Button>(R.id.btnModificarEjer).visibility = View.VISIBLE
            findViewById<Button>(R.id.btnGuardarEjercicio).visibility = View.GONE
            lifecycleScope.launch {
               val ejer = db.getEjercicioDao().getEjercicioById(idWorkout)
                findViewById<EditText>(R.id.etName).setText(ejer?.name)
                findViewById<EditText>(R.id.etDesc).setText(ejer?.desc)
                findViewById<EditText>(R.id.etTiempo).setText(ejer?.time.toString())
                findViewById<EditText>(R.id.etName).setText(idWorkout)
            }

        }
        findViewById<Button>(R.id.btnModificarEjer).setOnClickListener {
            val nombre = findViewById<EditText>(R.id.etName).text.toString().trim()
            val levelText = findViewById<EditText>(R.id.editTextNivel).text.toString()
            val video = findViewById<EditText>(R.id.editTextVideo).text.toString().trim()
        }

        findViewById<Button>(R.id.btnGuardarEjercicio).setOnClickListener {
            val nombre = findViewById<EditText>(R.id.etName).text.toString().trim()
            val desc = findViewById<EditText>(R.id.etDesc).text.toString().trim()
            val tiempo = findViewById<EditText>(R.id.etTiempo).text.toString().trim()
            if (nombre.isEmpty() || desc.isEmpty() || tiempo.isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.rellena_todos_los_campos), Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener

            }
            val time = tiempo.toInt()
            if (time < 0) {
                Toast.makeText(
                    this,
                    getString(R.string.tiempoIncorrecto), Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener

            }
            lifecycleScope.launch {
                val exist = db.getEjercicioDao().ejerExists(idWorkout)
                if (exist) {
                    Toast.makeText(
                        this@CRUDEjercicios,
                        getString(R.string.ejercicioExistente), Toast.LENGTH_SHORT
                    ).show()
                    return@launch
                }
                db.getEjercicioDao().registrarEjercicio(nombre, desc, time, idWorkout)

                Toast.makeText(
                    this@CRUDEjercicios,
                    getString(R.string.ejercicioAnadido), Toast.LENGTH_SHORT
                ).show()
                return@launch
            }
        }
        findViewById<Button>(R.id.btnAtrasCRUDEjer).setOnClickListener {
            finish()
        }
    }

}

