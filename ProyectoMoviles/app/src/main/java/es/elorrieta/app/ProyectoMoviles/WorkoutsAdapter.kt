package es.elorrieta.app.ProyectoMoviles

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import es.elorrieta.app.ProyectoMoviles.room.entity.Workout

class WorkoutsAdapter (private val listaWorkouts: List<Workout>) :
    RecyclerView.Adapter<WorkoutsAdapter.WorkoutViewHolder>() {
        // 1. Infla el diseño XML (item_language) y crea el ViewHolder
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.workouts_item_layout, parent, false)
            return WorkoutViewHolder(view)
        }

        // 2. Conecta los datos de un elemento de la lista con las vistas de la fila
        override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
            holder.bind(listaWorkouts[position])
        }

        // 3. Indica el tamaño total de la lista de datos
        override fun getItemCount(): Int = listaWorkouts.size

        // Clase interna ViewHolder encargada de guardar las referencias de los elementos visuales
        class WorkoutViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            private val txtNombre: TextView = view.findViewById(R.id.tvNombreWorkoutsItem)
            private val txtNivel: TextView = view.findViewById(R.id.tvNivelWorkoutsItem)
            fun bind(work: Workout) {
                txtNombre.text = work.name
                txtNivel.text = work.level.toString()
            }
        }
    }