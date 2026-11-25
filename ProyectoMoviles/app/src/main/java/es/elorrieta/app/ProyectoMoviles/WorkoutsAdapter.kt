package es.elorrieta.app.ProyectoMoviles

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import es.elorrieta.app.ProyectoMoviles.room.entity.Workout

class WorkoutsAdapter(
    private val listaCompleta: List<Workout>,
    private val onClickWorkout: (Workout) -> Unit,
    private val onClickVideo: (String?) -> Unit
) : RecyclerView.Adapter<WorkoutsAdapter.WorkoutViewHolder>() {

    // Lista que se muestra en pantalla (empieza con todos los workouts)
    private var listaFiltrada: List<Workout> = listaCompleta

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.workouts_item_layout, parent, false)
        return WorkoutViewHolder(view)
    }

    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        val workout = listaFiltrada[position]
        holder.bind(workout, onClickWorkout, onClickVideo)
    }

    override fun getItemCount(): Int = listaFiltrada.size

    @SuppressLint("NotifyDataSetChanged")
    fun filtrarPorNivel(nivelTexto: String) {
        listaFiltrada = if (nivelTexto.isBlank()) {
            listaCompleta
        } else {
            val nivelBuscado = nivelTexto.toIntOrNull()
            if (nivelBuscado != null) {
                listaCompleta.filter { it.level == nivelBuscado }
            } else {
                emptyList()
            }
        }
        notifyDataSetChanged()
    }

    class WorkoutViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val txtNombre: TextView = view.findViewById(R.id.tvNombreWorkoutsItem)
        private val txtNivel: TextView = view.findViewById(R.id.tvNivelWorkoutsItem)

        fun bind(
            workout: Workout,
            onClickWorkout: (Workout) -> Unit,
            onClickVideo: (String?) -> Unit
        ) {
            txtNombre.text = workout.name
            txtNivel.text = workout.level.toString()

            // Al pulsar la tarjeta del workout, entramos a sus ejercicios
            itemView.setOnClickListener {
                onClickWorkout(workout)
            }
        }
    }
}