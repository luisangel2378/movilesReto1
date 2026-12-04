package es.elorrieta.app.ProyectoMoviles.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.net.toUri
import androidx.core.os.LocaleListCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import es.elorrieta.app.ProyectoMoviles.R
import es.elorrieta.app.ProyectoMoviles.adapters.WorkoutsAdapter
import es.elorrieta.app.ProyectoMoviles.utilities.AppSession
import es.elorrieta.app.ProyectoMoviles.utilities.db
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class Workouts : AppCompatActivity() {

    private lateinit var adapter: WorkoutsAdapter
    private lateinit var recycler: RecyclerView
    private lateinit var etFiltrar: EditText
    private var idCliente: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_workouts)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val appSes = application as AppSession
        val idiomaUsuario = appSes.usuActual?.idiom ?: "es"
        val idiomaActual = AppCompatDelegate.getApplicationLocales().toLanguageTags().take(2).ifEmpty { "es" }
        if (idiomaActual != idiomaUsuario) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(idiomaUsuario))
        }
        val extraCliente = intent.getIntExtra("Id cliente", -1)
        idCliente = if (extraCliente > 0) extraCliente else (appSes.usuActual?.id ?: 0)
        recycler = findViewById(R.id.recyclerWorkouts)
        etFiltrar = findViewById(R.id.etFiltrarWorkouts)
        val btnFiltrar = findViewById<ImageButton>(R.id.btnFiltrarWorkouts)

        recycler.layoutManager = LinearLayoutManager(this)

        val annadir = findViewById<Button>(R.id.btnAnnadirWorkouts)
        if (appSes.usuActual!!.typeUser == "admin") {
            annadir.visibility = View.VISIBLE
        }
        annadir.setOnClickListener {
            val intent = Intent(this, CRUDWorkout::class.java)
            intent.putExtra("accion", "insert")
            startActivity(intent)
        }

        btnFiltrar.setOnClickListener {
            val filtro = etFiltrar.text.toString().trim()
            if (::adapter.isInitialized) {
                adapter.filtrarPorNivel(filtro)
            }
        }

        findViewById<Button>(R.id.btnAtrasWorkouts).setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        cargarWorkouts()
    }

    private fun cargarWorkouts() {
        lifecycleScope.launch {
            val (listaWorkouts, mapaPorcentajes) = withContext(Dispatchers.IO) {
                val workouts = db.getWorkoutDao().getAllOrdered()
                val idsEjerciciosHechos = db.getEjercicioHechoDao()
                    .getIdsEjerciciosHechos(idCliente)
                    .toSet()

                val porcentajes = workouts.associate { workout ->
                    val ejerciciosDelWorkout = db.getEjercicioDao().getEjerciciosPorWorkout(workout.id)
                    val total = ejerciciosDelWorkout.size
                    val hechos = ejerciciosDelWorkout.count { it.id in idsEjerciciosHechos }

                    val porcentaje = if (total > 0) (hechos * 100) / total else 0
                    workout.id to porcentaje
                }

                Pair(workouts, porcentajes)
            }

            if (listaWorkouts.isEmpty()) {
                Toast.makeText(
                    this@Workouts,
                    getString(R.string.no_hay_workouts_disponibles),
                    Toast.LENGTH_LONG
                ).show()
            }

            adapter = WorkoutsAdapter(
                listaCompleta = listaWorkouts,
                porcentajesCompletados = mapaPorcentajes,
                onClickWorkout = { workoutSeleccionado ->
                    val appSes = application as AppSession
                    val nivelUsuario = appSes.usuActual?.lvl ?: 0

                    if (appSes.usuActual?.typeUser != "admin" && workoutSeleccionado.level > nivelUsuario) {
                        Toast.makeText(
                            this@Workouts,
                            getString(
                                R.string.necesitas_nivel_para_hacer_este_workout,
                                workoutSeleccionado.level
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        lifecycleScope.launch {
                            val ejerciciosDelWorkout = withContext(Dispatchers.IO) {
                                db.getEjercicioDao().getEjerciciosPorWorkout(workoutSeleccionado.id)
                            }

                            if (appSes.usuActual?.typeUser != "admin" && ejerciciosDelWorkout.isEmpty()) {
                                Toast.makeText(
                                    this@Workouts,
                                    getString(R.string.este_workout_est_vac_o_y_no_tiene_ejercicios_disponibles),
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                val intent = Intent(this@Workouts, Ejercicios::class.java).apply {
                                    putExtra("Id workout", workoutSeleccionado.id)
                                    putExtra("Id cliente", idCliente)
                                }
                                startActivity(intent)
                                finish()
                            }
                        }
                    }

                    startActivity(intent)
                    finish()

                },
                onClickVideo = { urlVideo ->
                    if (!urlVideo.isNullOrBlank()) {
                        if (urlVideo.startsWith("https://www.youtube.com")) {
                            val intent = Intent(Intent.ACTION_VIEW, urlVideo.toUri())
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            intent.setPackage("com.android.chrome")
                            try {
                                startActivity(intent)
                            } catch (_: Exception) {
                                Toast.makeText(
                                    this@Workouts,
                                    getString(R.string.no_hay_navegador_disponible),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }else{
                            Toast.makeText(this@Workouts,
                                getString(R.string.el_video_no_est_disponible), Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            )
            recycler.adapter = adapter
        }
        val annadir = findViewById<Button>(R.id.btnAnnadirWorkouts)
        val appSes = application as AppSession
        if(appSes.usuActual!!.typeUser =="admin"){
            annadir.visibility = View.VISIBLE
        }
        annadir.setOnClickListener {
            intent = Intent(this, CRUDWorkout::class.java)
            intent.putExtra("accion", "insert")

            startActivity(intent)
        }
        val filtroActual = etFiltrar.text.toString().trim()
        if (filtroActual.isNotEmpty()) {
            adapter.filtrarPorNivel(filtroActual)
        }
    }

}

