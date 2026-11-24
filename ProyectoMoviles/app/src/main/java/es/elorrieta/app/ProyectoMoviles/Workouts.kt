package es.elorrieta.app.ProyectoMoviles

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import es.elorrieta.app.ProyectoMoviles.room.entity.Workout

class Workouts : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_workouts)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<Button>(R.id.btnAtrasWorkouts).setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }

        // 1. Instanciar y rellenar la lista de datos
        val listaWorkouts = mutableListOf<Workout>(
            //Los workouts irian aqui
        )

        // 2. Buscar el RecyclerView en el layout general de la actividad
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerWorkouts)

        // 3. Configurar el LayoutManager (lista vertical estándar)
        recyclerView.layoutManager = LinearLayoutManager(this)
        // Si “this” da error en un fragment, usa “requireContext()”

        // 4. Asignar el adaptador personalizado pasándole los datos
        val adapter = WorkoutsAdapter(listaWorkouts)
        recyclerView.adapter = adapter

    }
}