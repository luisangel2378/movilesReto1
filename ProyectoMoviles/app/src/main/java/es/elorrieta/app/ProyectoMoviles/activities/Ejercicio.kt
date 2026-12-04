package es.elorrieta.app.ProyectoMoviles.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import es.elorrieta.app.ProyectoMoviles.R
import es.elorrieta.app.ProyectoMoviles.room.entity.EjercicioHecho
import es.elorrieta.app.ProyectoMoviles.room.entity.WorkoutHecho
import es.elorrieta.app.ProyectoMoviles.utilities.AppSession
import es.elorrieta.app.ProyectoMoviles.utilities.db
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class Ejercicio : AppCompatActivity() {
    private var idEjercicio: Int = 0
    private var idWorkout: Int = 0
    private var idCliente: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val appSes = application as AppSession
        val db = appSes.db
        idEjercicio = intent.getIntExtra("Id ejercicio", 0)
        idWorkout = intent.getIntExtra("Id workout", 0)
        val extraCliente = intent.getIntExtra("Id cliente", -1)
        idCliente = if (extraCliente > 0) extraCliente else (appSes.usuActual?.id ?: 0)


        val btnCompletar = findViewById<Button>(R.id.btnCompletarEje)
        val btnDescompletar = findViewById<Button>(R.id.btnDescompletarEje)

        cargarDetalle()

        btnCompletar.setOnClickListener {
            completarEjercicio()
        }


        btnDescompletar.setOnClickListener {
            desmarcarEjercicio()
        }

        findViewById<Button>(R.id.btnSalirEje).setOnClickListener {
            val intent = Intent(this@Ejercicio, Ejercicios::class.java).apply {
                putExtra("Id workout", idWorkout)
                putExtra("Id cliente", idCliente)
            }
            startActivity(intent)
            finish()
        }
        val user = appSes.usuActual
        if(user?.typeUser == "admin"){
            btnDescompletar.visibility = View.INVISIBLE
            btnCompletar.visibility = View.INVISIBLE
            findViewById<Button>(R.id.btnEditEjerc).visibility = View.VISIBLE
            findViewById<Button>(R.id.btnEliminarEjer).visibility = View.VISIBLE
        }
        findViewById<Button>(R.id.btnEditEjerc).setOnClickListener {
            val intent = Intent(this, CRUDEjercicios::class.java)
            intent.putExtra("accion", "update")
            intent.putExtra("idEjercicio", idEjercicio)
            intent.putExtra("idWorkout", idWorkout)
            startActivity(intent)
            finish()
        }
        findViewById<Button>(R.id.btnEliminarEjer).setOnClickListener {
            AlertDialog.Builder(this).setTitle(getString(R.string.eliminar))
                .setMessage(getString(R.string.estas_seguro_de_querer_eliminar_el_ejercicio))
                .setPositiveButton(getString(R.string.confirmar)) { _, _ ->
                lifecycleScope.launch {
                    withContext(Dispatchers.IO) {
                        db.getEjercicioDao().deleteEjercicioID(idEjercicio)
                    }
                    Toast.makeText(
                        this@Ejercicio,
                        R.string.ejerEliminado,
                        Toast.LENGTH_SHORT
                    ).show()
                    val intent = Intent(this@Ejercicio, Ejercicios::class.java).apply {
                        putExtra("Id workout", idWorkout)
                        putExtra("Id cliente", idCliente)
                    }
                    startActivity(intent)
                    finish()
                }
            }.setNegativeButton(getString(R.string.cancelar), null)
                .show()
        }
    }



    @SuppressLint("SetTextI18n")
    private fun cargarDetalle() {
        val tvWorkout = findViewById<TextView>(R.id.tvWorkoutEje)
        val tvNombre = findViewById<TextView>(R.id.tvEjercicioEje)
        val tvDesc = findViewById<TextView>(R.id.tvDescripcionEje)

        lifecycleScope.launch {
            val datos = withContext(Dispatchers.IO) {
                val workout = db.getWorkoutDao().selectWorkout(idWorkout).firstOrNull()
                val ejercicio = db.getEjercicioDao().getEjercicioById(idEjercicio)
                val hecho = db.getEjercicioHechoDao().estaCompletado(idCliente, idEjercicio)
                Triple(workout, ejercicio, hecho)
            }

            val (workout, ejercicio, estaCompletado) = datos
            if (ejercicio == null) {
                Toast.makeText(
                    this@Ejercicio,
                    getString(R.string.no_hay_ejercicios_disponibles),
                    Toast.LENGTH_LONG
                ).show()
                tvNombre.text = getString(R.string.no_hay_ejercicios_disponibles)
                return@launch
            }

            val estadoTexto = if (estaCompletado) getString(R.string.completado) else getString(R.string.no_completado)
            tvWorkout.text = workout?.name ?: ""
            tvNombre.text = ejercicio.name
            tvDesc.text =
                getString(
                    R.string.tiempo_estimado_seg_estado,
                    ejercicio.desc,
                    ejercicio.time,
                    estadoTexto
                )

            val appSes = application as AppSession
            findViewById<TextView>(R.id.tvNivelCabecera)?.text =
                getString(R.string.nivel, appSes.usuActual?.lvl)
        }
    }

    private fun completarEjercicio() {
        lifecycleScope.launch {
            withContext(Dispatchers.IO) {

                val ejerciciosWorkout = db.getEjercicioDao().getEjerciciosPorWorkout(idWorkout)
                for ((id) in ejerciciosWorkout) {
                    db.getEjercicioHechoDao().insertar(
                        EjercicioHecho(clientId = idCliente, ejercicioID = id)
                    )
                    if (id == idEjercicio) break
                }

                val idsHechos = db.getEjercicioHechoDao().getIdsEjerciciosHechos(idCliente).toSet()
                if (ejerciciosWorkout.isNotEmpty() && ejerciciosWorkout.all { it.id in idsHechos }) {
                    db.getWorkoutHechoDao().insertar(
                        WorkoutHecho(clientId = idCliente, workoutId = idWorkout)
                    )
                }
                actualizarNivelUsuario()
            }
            cargarDetalle()
        }
    }

    private fun desmarcarEjercicio() {
        lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                db.getWorkoutHechoDao().borrar(idCliente, idWorkout)

                val ejerciciosWorkout = db.getEjercicioDao().getEjerciciosPorWorkout(idWorkout)
                var empezarABorrar = false
                for ((id) in ejerciciosWorkout) {
                    if (id == idEjercicio) empezarABorrar = true
                    if (empezarABorrar) {
                        db.getEjercicioHechoDao().borrar(idCliente, id)
                    }
                }
                actualizarNivelUsuario()
            }
            cargarDetalle()
        }
    }

    private suspend fun actualizarNivelUsuario() {
        val appSes = application as AppSession
        val nivelActual = appSes.usuActual?.lvl ?: 0
        val workout = db.getWorkoutDao().selectWorkout(idWorkout).firstOrNull() ?: return

        val ejerciciosWorkout = db.getEjercicioDao().getEjerciciosPorWorkout(idWorkout)
        val idsHechos = db.getEjercicioHechoDao().getIdsEjerciciosHechos(idCliente).toSet()
        val workoutCompletado = ejerciciosWorkout.isNotEmpty() && ejerciciosWorkout.all { it.id in idsHechos }

        var nuevoNivel = nivelActual

        if(workoutCompletado){
            if(workout.level == nivelActual){
                nuevoNivel = nivelActual + 1
            }
        }else {
            if (nivelActual > 0 && workout.level == nivelActual - 1) {
                val todosWorkouts = db.getWorkoutDao().getAllOrdered()
                val workoutsDeEseNivel = todosWorkouts.filter { it.level == nivelActual - 1 }
                val algunoSigueHecho = workoutsDeEseNivel.any { w ->
                    val ejs = db.getEjercicioDao().getEjerciciosPorWorkout(w.id)
                    ejs.isNotEmpty() && ejs.all {it.id in idsHechos}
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