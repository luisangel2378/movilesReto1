package es.elorrieta.app.ProyectoMoviles.activities

import android.content.Intent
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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CRUDEjercicios : AppCompatActivity() {
    private var accion:String? = ""
    private var idWorkout = 0
    private var idEjercicio = 0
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
        idEjercicio = intent.getIntExtra("idEjercicio", 0)
        findViewById<EditText>(R.id.etIDWork).isEnabled = false
        accion = intent.getStringExtra("accion")
        if (accion == "insert") {
            findViewById<Button>(R.id.btnGuardarEjercicio).visibility = View.VISIBLE
            findViewById<Button>(R.id.btnModificarEjer).visibility = View.GONE
            findViewById<EditText>(R.id.etIDWork).setText(idWorkout.toString())
        } else if (accion == "update") {
            findViewById<Button>(R.id.btnModificarEjer).visibility = View.VISIBLE
            findViewById<Button>(R.id.btnGuardarEjercicio).visibility = View.GONE
            lifecycleScope.launch {

                val ejer = withContext(Dispatchers.IO) {
                     db.getEjercicioDao().getEjercicioById(idEjercicio)

                }
                findViewById<EditText>(R.id.etName).setText(ejer?.name)
                findViewById<EditText>(R.id.etDesc).setText(ejer?.desc)
                findViewById<EditText>(R.id.etTiempo).setText(ejer?.time.toString())
                findViewById<EditText>(R.id.etIDWork).setText(idWorkout.toString())
            }

        }
        findViewById<Button>(R.id.btnModificarEjer).setOnClickListener {
            val nombre = findViewById<EditText>(R.id.etName).text.toString().trim()
            val desc = findViewById<EditText>(R.id.etDesc).text.toString()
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
                var error : String? = null
                withContext(Dispatchers.IO) {
                    try {
                        db.getEjercicioDao().updateEjercicio(nombre, desc, time, idEjercicio)


                    }catch (e : Exception){
                        error = e.message

                    }

                }
                if (error == null){
                    Toast.makeText(
                        this@CRUDEjercicios,
                        getString(R.string.se_ha_modificado_correctamente),
                        Toast.LENGTH_LONG
                    ).show()
                    val intent = Intent(
                        this@CRUDEjercicios,
                        es.elorrieta.app.ProyectoMoviles.activities.Ejercicio::class.java
                    ).apply {
                        putExtra("Id ejercicio", idEjercicio)
                        putExtra("Id workout", idWorkout)
                        putExtra("Id cliente", appSes.usuActual?.id)
                    }
                    startActivity(intent)
                    finish()

                }else{
                    Toast.makeText(
                        this@CRUDEjercicios,
                        getString(R.string.error_al_actualizar),
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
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
                withContext(Dispatchers.IO) {
                    val exist = db.getEjercicioDao().ejerExists(idEjercicio)
                    if (exist) {
                        Toast.makeText(
                            this@CRUDEjercicios,
                            getString(R.string.ejercicioExistente), Toast.LENGTH_SHORT
                        ).show()
                        return@withContext
                    }
                    db.getEjercicioDao().registrarEjercicio(nombre, desc, time, idWorkout)


                }
                Toast.makeText(
                    this@CRUDEjercicios,
                    getString(R.string.ejercicioAnadido), Toast.LENGTH_SHORT
                ).show()
            }

        }
        findViewById<Button>(R.id.btnAtrasCRUDEjer).setOnClickListener {
            if(accion == "insert") {
                val intent = Intent(this@CRUDEjercicios, Ejercicios::class.java)
                intent.putExtra("Id workout", idWorkout)
                intent.putExtra("Id ejercicio", idEjercicio)
                startActivity(intent)
                finish()
            }else if(accion == "update") {
                val intent = Intent(this@CRUDEjercicios, Ejercicio::class.java)
                intent.putExtra("Id workout", idWorkout)
                intent.putExtra("Id ejercicio", idEjercicio)
                startActivity(intent)
                finish()
            }
        }
    }

}

