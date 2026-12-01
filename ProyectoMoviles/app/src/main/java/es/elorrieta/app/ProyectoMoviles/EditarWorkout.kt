package es.elorrieta.app.ProyectoMoviles

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.elorrieta.app.ProyectoMoviles.room.roomDatabase.RoomDB

class EditarWorkout : AppCompatActivity() {
    private lateinit var db: RoomDB
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_editar_workout)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    val nombre = findViewById<EditText>(R.id.editTextNombre)!!
    val nivel = findViewById<EditText>(R.id.editTextNivel)!!
    val video = findViewById<EditText>(R.id.editTextVideo)!!
}