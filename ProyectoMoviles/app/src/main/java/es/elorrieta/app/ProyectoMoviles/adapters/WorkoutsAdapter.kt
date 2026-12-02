package es.elorrieta.app.ProyectoMoviles.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import es.elorrieta.app.ProyectoMoviles.R
import es.elorrieta.app.ProyectoMoviles.room.entity.Workout

class WorkoutsAdapter(
    private val listaCompleta: List<Workout>,
    private val porcentajesCompletados: Map<Int, Int> = emptyMap(),
    private val onClickWorkout: (Workout) -> Unit,
    private val onClickVideo: (String?) -> Unit
) : RecyclerView.Adapter<WorkoutsAdapter.WorkoutViewHolder>() {

    private var listaFiltrada: List<Workout> = listaCompleta

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.workouts_item_layout, parent, false)
        return WorkoutViewHolder(view)
    }

    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        val workout = listaFiltrada[position]
        val porcentaje = porcentajesCompletados[workout.id] ?: 0
        holder.bind(workout, porcentaje, onClickWorkout, onClickVideo)
    }

    override fun getItemCount(): Int = listaFiltrada.size

    @SuppressLint("NotifyDataSetChanged")
    fun filtrarPorNivel(nivelTexto: String) : Boolean{
        if (nivelTexto.isBlank()) {
            listaFiltrada = listaCompleta
            notifyDataSetChanged()
            return true
        }

        val nivelBuscado = nivelTexto.toIntOrNull()
        val resultados = if (nivelBuscado != null) {
            listaCompleta.filter { it.level == nivelBuscado }
        } else {
            emptyList()
        }
        if (resultados.isEmpty()) {
            return false
        } else {
            listaFiltrada = resultados
            notifyDataSetChanged()
            return true
        }
    }

    class WorkoutViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val txtNombre: TextView = view.findViewById(R.id.tvNombreWorkoutsItem)
        private val txtNivel: TextView = view.findViewById(R.id.tvNivelWorkoutsItem)
        private val txtCompletado: TextView = view.findViewById(R.id.tvCompletadoWorkoutsItem)
        private val txtPorcentaje: TextView = view.findViewById(R.id.tvPorWorkoutsItem)
        private val btnVideo: Button = view.findViewById(R.id.btnVideoWorkoutsItem)

        @SuppressLint("SetTextI18n")
        fun bind(
            workout: Workout,
            porcentaje: Int,
            onClickWorkout: (Workout) -> Unit,
            onClickVideo: (String?) -> Unit
        ) {
            txtNombre.text = workout.name
            txtNivel.text = workout.level.toString()

            txtPorcentaje.text = "$porcentaje%"
            txtCompletado.text = if (porcentaje == 100) itemView.context.getString(R.string.simbolo_completado) else itemView.context.getString(
                R.string.simbolo_no_completado)

            if (!workout.video.isNullOrBlank()) {
                btnVideo.visibility = View.VISIBLE
                btnVideo.setOnClickListener {
                    onClickVideo(workout.video)
                }
            } else {
                btnVideo.visibility = View.INVISIBLE
            }

            itemView.setOnClickListener {
                onClickWorkout(workout)
            }
        }
    }
}