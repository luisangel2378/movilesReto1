package es.elorrieta.app.ProyectoMoviles

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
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

class Ejercicios : AppCompatActivity() {

    private lateinit var adapter: EjerciciosAdapter
    private var idWorkout: Int = 0
    private var idCliente: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicios)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)){ v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val db = Room.databaseBuilder(
            applicationContext,
            RoomDB::class.java,
            "GimnasioDB"
        ).build()

        idWorkout = intent.getIntExtra("Id workout", 0)
        idCliente = intent.getIntExtra("Id cliente", 0)

        val recycler = findViewById<RecyclerView>(R.id.rvEjercicios)
        val etFiltro = findViewById<EditText>(R.id.etFiltroEjercicios)
        val btnFiltrar = findViewById<ImageButton>(R.id.btnFiltrarEjercicios)
        val tvError = findViewById<TextView>(R.id.tvErrorSinEjercicios)

        recycler.layoutManager = LinearLayoutManager(this)

        lifecycleScope.launch {
            val listaEjercicios = withContext(Dispatchers.IO){
                db.getEjercicioDao().getEjerciciosPorWorkout(idWorkout)
            }

            if (listaEjercicios.isEmpty()){
                recycler.visibility = View.GONE
                tvError.visibility = View.VISIBLE
            }else{
                recycler.visibility = View.VISIBLE
                tvError.visibility = View.GONE

                adapter = EjerciciosAdapter(
                    listaCompleta = listaEjercicios,
                    idsCompletados = 
                )
            }
        }
    }
}