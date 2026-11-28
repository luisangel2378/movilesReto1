package es.elorrieta.app.ProyectoMoviles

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
import es.elorrieta.app.ProyectoMoviles.room.roomDatabase.RoomDB
import kotlinx.coroutines.launch

class AnnadirWorkout : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_annadir_workout)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<Button>(R.id.btnAtrasAnnadirWorkouts).setOnClickListener {
            finish()
            val db = Room.databaseBuilder(
                applicationContext,
                RoomDB::class.java,
                getString(R.string.gimnasiodb)
            ).build()

            findViewById<Button>(R.id.btnAnnadirWorkout).setOnClickListener {
                val name = findViewById<EditText>(R.id.editTextNombre).text.toString().trim()
                val levelText = findViewById<EditText>(R.id.editTextNivel).text.toString()
                val video = findViewById<EditText>(R.id.editTextVideo).text.toString().trim()

                if (name.isEmpty() || levelText.isEmpty()) {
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

                    val existe = db.getWorkoutDao().workoutExists(name, level)

                    if (existe) {

                        db.getWorkoutDao().insertWorkout(name, level, video)
                        Toast.makeText(
                            this@AnnadirWorkout,
                            getString(R.string.workoutExistente), Toast.LENGTH_SHORT
                        ).show()
                        return@launch
                    }
                    db.getWorkoutDao().insertWorkout(name, level, video)
                    Toast.makeText(
                        this@AnnadirWorkout,
                        getString(R.string.workoutAnadido), Toast.LENGTH_SHORT
                    ).show()
                    return@launch
                }
            }
        }
    }
}