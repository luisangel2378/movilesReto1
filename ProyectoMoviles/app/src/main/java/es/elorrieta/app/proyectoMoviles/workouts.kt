package es.elorrieta.app.ProyectoMoviles

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import es.elorrieta.app.ProyectoMoviles.room.roomDatabase.RoomDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.core.net.toUri

private lateinit var adapter: WorkoutsAdapter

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

        val db = Room.databaseBuilder(
            applicationContext,
            RoomDB::class.java,
            "GimnasioDB"
        ).build()

        val idCliente = intent.getIntExtra("Id cliente", -1)
        val recycler = findViewById<RecyclerView>(R.id.recyclerWorkouts)
        val etFiltrar = findViewById<EditText>(R.id.etFiltrarWorkouts)
        val btnFiltrar = findViewById<ImageButton>(R.id.btnFiltrarWorkouts)

        recycler.layoutManager = LinearLayoutManager(this)


        lifecycleScope.launch {
            val listaWorkouts = withContext(Dispatchers.IO) {
                db.getWorkoutDao().getAllOrdered()
            }

            if (listaWorkouts.isEmpty()) {
                Toast.makeText(
                    this@Workouts,
                    getString(R.string.no_hay_workouts_disponibles),
                    Toast.LENGTH_LONG
                ).show()
            }

            // CORREGIDO: Creamos el adapter DENTRO del launch cuando ya tenemos listaWorkouts
            adapter = WorkoutsAdapter(
                listaCompleta = listaWorkouts,
                onClickWorkout = {workoutSeleccionado ->
                    val intent = Intent(this@Workouts, Ejercicios::class.java).apply {
                        putExtra("Id workout", workoutSeleccionado.id)
                        putExtra("Id cliente", idCliente)
                    }
                    startActivity(intent)
                    finish()
                },
                onClickVideo = {urlVideo ->
                    if(!urlVideo.isNullOrBlank()){
                        if(urlVideo.startsWith("https://")) {
                            val intent = Intent(Intent.ACTION_VIEW, urlVideo.toUri())
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            intent.setPackage("com.android.chrome")
                            try {
                                startActivity(intent)
                            } catch (e: Exception) {
                                Toast.makeText(this@Workouts,
                                    getString(R.string.no_hay_navegador_disponible), Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
            )
            recycler.adapter = adapter
        }
        val annadir = findViewById<Button>(R.id.btnAnnadirWorkouts)
        val appSes = application as AppSession
        if(appSes.usuActual!!.typeUser.equals("admin")){
            annadir.visibility = View.VISIBLE
        }
        annadir.setOnClickListener {
            intent = Intent(this, AnnadirWorkout::class.java)
            startActivity(intent)
        }

        btnFiltrar.setOnClickListener {
            val filtro = etFiltrar.text.toString().trim()
            if(::adapter.isInitialized){
                adapter.filtrarPorNivel(filtro)
            }
        }

        findViewById<Button>(R.id.btnAtrasWorkouts).setOnClickListener {
            intent = Intent(this, Login::class.java)
            startActivity(intent)
            finish()
        }
        
    }
}