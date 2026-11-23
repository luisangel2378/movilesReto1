package es.elorrieta.app.ProyectoMoviles

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Workout : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_workout)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tipoUsuario = intent.getStringExtra("Tipo cliente")

        if (tipoUsuario == "entrenador") {
            // Mostrar opciones de entrenador (ej. crear o editar rutinas)
        } else if (tipoUsuario == "cliente") {
            // Mostrar vista de cliente (ej. solo lectura o marcar ejercicios)
        }
    }
}