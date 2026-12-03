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

class AnnadirWorkout : AppCompatActivity() {

    private var idWorkout: Int = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_annadir_workout)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        idWorkout = intent.getIntExtra("Id workout", 0)
        val accion =  intent.getStringExtra("accion")
        if (accion == "update"){
            idWorkout = intent.getIntExtra("id", 0)
            findViewById<Button>(R.id.btnModificar).visibility = View.VISIBLE
            findViewById<Button>(R.id.btnGuardar).visibility = View.GONE
            val nombre = intent.getStringExtra("name")
            val nivel = intent.getIntExtra("level", 0)
            val video = intent.getStringExtra("video")
            findViewById<EditText>(R.id.editTextNombre).setText(nombre)
            findViewById<EditText>(R.id.editTextNivel).setText(nivel.toString())
            findViewById<EditText>(R.id.editTextVideo).setText(video)

        }else if ( accion == "insert"){
            idWorkout = intent.getIntExtra("Id workout", 0)
            findViewById<Button>(R.id.btnGuardar).visibility = View.VISIBLE
            findViewById<Button>(R.id.btnModificar).visibility = View.GONE
        }

        val appSes = application as AppSession
        val db = appSes.db
        findViewById<Button>(R.id.btnAtrasAnnadirWorkouts).setOnClickListener {
            if (accion == "insert"){
                val intent = Intent(this, Workouts::class.java)
                intent.putExtra("Id workout", idWorkout)
                startActivity(intent)

            }else if (accion == "update"){
                val intent = Intent(this, Ejercicios::class.java)
                intent.putExtra("Id workout", idWorkout)
                startActivity(intent)
            }
            finish()

        }

        findViewById<Button>(R.id.btnModificar).setOnClickListener {
            val idWorkout = intent.getIntExtra("id", 0)
            val nombre = findViewById<EditText>(R.id.editTextNombre).text.toString().trim()
            val levelText = findViewById<EditText>(R.id.editTextNivel).text.toString()
            val video = findViewById<EditText>(R.id.editTextVideo).text.toString().trim()

            if (nombre.isEmpty() || levelText.isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.rellena_todos_los_campos), Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            val level = levelText.toInt()
            if (level !in 0..3) {
                Toast.makeText(
                    this,
                    getString(R.string.nivelFueraRangos), Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            lifecycleScope.launch {
                try {
                    withContext(Dispatchers.IO){
                        db.getWorkoutDao().updateWorkout(nombre, level, video, idWorkout)
                    }
                    Toast.makeText(
                        this@AnnadirWorkout,
                        "Se ha modificado correctamente",
                        Toast.LENGTH_LONG
                    ).show()

                }catch (e : Exception){
                    Toast.makeText(
                        this@AnnadirWorkout,
                        "Error al actualizar: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }

            }


        }
        findViewById<Button>(R.id.btnGuardar).setOnClickListener {

            val nombre = findViewById<EditText>(R.id.editTextNombre).text.toString().trim()
            val levelText = findViewById<EditText>(R.id.editTextNivel).text.toString()
            val video = findViewById<EditText>(R.id.editTextVideo).text.toString().trim()

            if (nombre.isEmpty() || levelText.isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.rellena_todos_los_campos), Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener

            }
            val level = levelText.toInt()
            if (level !in 0..3) {
                Toast.makeText(
                    this,
                    getString(R.string.nivelFueraRangos), Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }


            lifecycleScope.launch {

                val existe = db.getWorkoutDao().workoutExists(nombre, level)

                if (existe) {

                    db.getWorkoutDao().insertWorkout(nombre, level, video)
                    Toast.makeText(
                        this@AnnadirWorkout,
                        getString(R.string.workoutExistente), Toast.LENGTH_SHORT
                    ).show()
                    return@launch
                }
                db.getWorkoutDao().insertWorkout(nombre, level, video)
                Toast.makeText(
                    this@AnnadirWorkout,
                    getString(R.string.workoutAnadido), Toast.LENGTH_SHORT
                ).show()
                return@launch
            }
        }

    }
}