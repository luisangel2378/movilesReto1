package es.elorrieta.app.proyectoMoviles.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import es.elorrieta.app.proyectoMoviles.R
import es.elorrieta.app.proyectoMoviles.adapters.EjerciciosAdapter
import es.elorrieta.app.proyectoMoviles.room.entity.Ejercicio
import es.elorrieta.app.proyectoMoviles.room.entity.EjercicioHecho
import es.elorrieta.app.proyectoMoviles.room.entity.WorkoutHecho
import es.elorrieta.app.proyectoMoviles.utilities.AppSession
import es.elorrieta.app.proyectoMoviles.utilities.db
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class Ejercicios : AppCompatActivity() {

    private lateinit var adapter: EjerciciosAdapter
    private var listaEjercicios: List<Ejercicio> = emptyList()
    private var idWorkout: Int = 0
    private var idCliente: Int = 0

    private var idEjercicio : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicios)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val appSes = application as AppSession
        val db = appSes.db
        idWorkout = intent.getIntExtra("Id workout", 0)
        val extraCliente = intent.getIntExtra("Id cliente", -1)
        idCliente = if (extraCliente > 0) extraCliente else (appSes.usuActual?.id ?: 0)

        val recycler = findViewById<RecyclerView>(R.id.rvEjercicios)
        val etFiltro = findViewById<EditText>(R.id.etFiltroEjercicios)
        val btnFiltrar = findViewById<ImageButton>(R.id.btnFiltrarEjercicios)
        val tvError = findViewById<TextView>(R.id.tvErrorSinEjercicios)
        val btnCompletar = findViewById<Button>(R.id.btnCompletarWorkout)
        val btnDesmarcar = findViewById<Button>(R.id.btnDesmarcarWorkout)

        recycler.layoutManager = LinearLayoutManager(this)

        lifecycleScope.launch {
            listaEjercicios = withContext(Dispatchers.IO) {
                db.getEjercicioDao().getEjerciciosPorWorkout(idWorkout)
            }

            if (listaEjercicios.isEmpty()) {
                recycler.visibility = View.GONE
                tvError.visibility = View.VISIBLE
            } else {
                recycler.visibility = View.VISIBLE
                tvError.visibility = View.GONE

                val idsHechos = withContext(Dispatchers.IO) {
                    db.getEjercicioHechoDao().getIdsEjerciciosHechos(idCliente).toSet()
                }

                adapter = EjerciciosAdapter(
                    listaCompleta = listaEjercicios,
                    idsCompletados = idsHechos,
                    onClickEjercicio = { ejercicio ->
                        idEjercicio = ejercicio.id
                        val intent = Intent(
                            this@Ejercicios,
                            es.elorrieta.app.proyectoMoviles.activities.Ejercicio::class.java
                        ).apply {
                            putExtra("Id ejercicio", ejercicio.id)
                            putExtra("Id workout", idWorkout)
                            putExtra("Id cliente", idCliente)
                        }
                        startActivity(intent)

                    }
                )
                recycler.adapter = adapter
            }
        }

        if (appSes.usuActual?.typeUser == "admin") {
            btnCompletar.visibility = View.INVISIBLE
            btnDesmarcar.visibility = View.INVISIBLE
            findViewById<Button>(R.id.btnEliminarWorkoutEjercicios).visibility = View.VISIBLE
            findViewById<Button>(R.id.btnAnnadirEjercicio).visibility = View.VISIBLE
            findViewById<Button>(R.id.btnEditarWorkout).visibility = View.VISIBLE
        }

        findViewById<Button>(R.id.btnEditarWorkout).setOnClickListener {

            lifecycleScope.launch {

                val resultado = withContext(Dispatchers.IO) {
                    db.getWorkoutDao().editarWorkout(idWorkout)
                }
                if (resultado != null) {
                    val intent = Intent(this@Ejercicios, CRUDWorkout::class.java)
                    intent.putExtra("name", resultado.name)
                    intent.putExtra("level", resultado.level)
                    intent.putExtra("video", resultado.video)

                    intent.putExtra("id", idWorkout)
                    intent.putExtra("accion", "update")

                    startActivity(intent)
                    finish()
                }

            }


        }
        findViewById<Button>(R.id.btnAnnadirEjercicio).setOnClickListener {
            val intent = Intent(this, CRUDEjercicios::class.java)
            intent.putExtra("idWorkout",idWorkout)
            intent.putExtra("idEjercicio", idEjercicio)
            intent.putExtra("accion", "insert")
            startActivity(intent)
        }
        findViewById<Button>(R.id.btnEliminarWorkoutEjercicios).setOnClickListener {
            AlertDialog.Builder(this).setTitle(getString(R.string.eliminar))
                .setMessage(getString(R.string.estas_seguro_de_querer_eliminar_el_workout))
                .setPositiveButton(getString(R.string.confirmar)) { _, _ ->
                    lifecycleScope.launch {
                        withContext(Dispatchers.IO){
                            db.getWorkoutDao().deleteWorkoutID(idWorkout)
                        }
                        listaEjercicios = withContext(Dispatchers.IO){
                            db.getEjercicioDao().getEjerciciosPorWorkout(idWorkout)
                        }
                        if (::adapter.isInitialized){
                            adapter.actualizarLista(listaEjercicios)
                        }
                        val intent = Intent(this@Ejercicios,Workouts::class.java)
                        startActivity(intent)
                        finish()
                    }
                }
                .setNegativeButton(getString(R.string.cancelar), null)
                .show()
        }
        btnFiltrar.setOnClickListener {
            val texto = etFiltro.text.toString().trim()
            if (::adapter.isInitialized) {
                val hayResultados = adapter.filtrar(texto)
                if (!hayResultados) {
                    Toast.makeText(
                        this@Ejercicios,
                        getString(R.string.no_hay_ejercicios_disponibles),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        btnCompletar.setOnClickListener {
            if (listaEjercicios.isEmpty()) return@setOnClickListener

            lifecycleScope.launch {
                withContext(Dispatchers.IO) {
                    db.getWorkoutHechoDao().insertar(WorkoutHecho(clientId = idCliente, workoutId = idWorkout))
                    for ((id) in listaEjercicios) {
                        db.getEjercicioHechoDao().insertar(EjercicioHecho(clientId = idCliente, ejercicioID = id))
                    }
                    actualizarNivelUsuario(appSes)
                }
                val todosLosIds = listaEjercicios.map { it.id }.toSet()
                if (::adapter.isInitialized) {
                    adapter.actualizarCompletados(todosLosIds)
                }
                findViewById<TextView>(R.id.tvNivelCabecera)?.text = getString(R.string.nivel, appSes.usuActual?.lvl)
            }
        }

        btnDesmarcar.setOnClickListener {
            if (listaEjercicios.isEmpty()) return@setOnClickListener

            lifecycleScope.launch {
                withContext(Dispatchers.IO) {
                    db.getWorkoutHechoDao().borrar(idCliente, idWorkout)
                    for ((id) in listaEjercicios) {
                        db.getEjercicioHechoDao().borrar(idCliente, id)
                    }
                    actualizarNivelUsuario(appSes)
                }
                if (::adapter.isInitialized) {
                    adapter.actualizarCompletados(emptySet())
                }
                findViewById<TextView>(R.id.tvNivelCabecera)?.text = getString(R.string.nivel, appSes.usuActual?.lvl)
            }
        }

        findViewById<Button>(R.id.btnVolverEjercicios).setOnClickListener {
            val intent = Intent(this, Workouts::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        if (::adapter.isInitialized) {
            lifecycleScope.launch {
                val idsHechos = withContext(Dispatchers.IO) {
                    db.getEjercicioHechoDao().getIdsEjerciciosHechos(idCliente).toSet()
                }
                adapter.actualizarCompletados(idsHechos)
            }
        }
    }

    private suspend fun actualizarNivelUsuario(appSes: AppSession) {
        val nivelActual = appSes.usuActual?.lvl ?: 0
        val workout = db.getWorkoutDao().selectWorkout(idWorkout).firstOrNull() ?: return

        val ejerciciosWorkout = db.getEjercicioDao().getEjerciciosPorWorkout(idWorkout)
        val idsHechos = db.getEjercicioHechoDao().getIdsEjerciciosHechos(idCliente).toSet()
        val workoutCompletado = ejerciciosWorkout.isNotEmpty() && ejerciciosWorkout.all { it.id in idsHechos }

        var nuevoNivel = nivelActual

        if (workoutCompletado) {
            if (workout.level == nivelActual) {
                nuevoNivel = nivelActual +1
            }
        } else {
            if (nivelActual > 0 && workout.level == nivelActual - 1) {
                val todosWorkouts = db.getWorkoutDao().getAllOrdered()
                val workoutsDeEseNivel = todosWorkouts.filter { it.level == nivelActual - 1 }
                val algunoSigueHecho = workoutsDeEseNivel.any { w ->
                    val ejs = db.getEjercicioDao().getEjerciciosPorWorkout(w.id)
                    ejs.isNotEmpty() && ejs.all { it.id in idsHechos }
                }
                if (!algunoSigueHecho) {
                    nuevoNivel = nivelActual - 1
                }
            }
        }

        if (appSes.usuActual?.lvl != nuevoNivel) {
            db.getClienteDao().updateLvl(nuevoNivel, idCliente)
            appSes.usuActual?.lvl = nuevoNivel
        }
    }
}