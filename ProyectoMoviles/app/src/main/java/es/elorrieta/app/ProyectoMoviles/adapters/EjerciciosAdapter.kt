package es.elorrieta.app.ProyectoMoviles.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import es.elorrieta.app.ProyectoMoviles.R
import es.elorrieta.app.ProyectoMoviles.room.entity.Ejercicio

class EjerciciosAdapter (
    private var listaCompleta: List<Ejercicio>,
    private var idsCompletados: Set<Int>,
    private var onClickEjercicio: (Ejercicio) -> Unit
) : RecyclerView.Adapter<EjerciciosAdapter.EjercicioViewHolder>(){

    private var listaFiltrada: List<Ejercicio> = listaCompleta

    class EjercicioViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDesc: TextView = view.findViewById(R.id.tvDescEjercicio)
        val tvTiempo: TextView = view.findViewById(R.id.tvTiempoEjercicio)
        val tvCompletado: TextView = view.findViewById(R.id.tvCompletadoEjercicio)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EjercicioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ejercicio,parent,false)
        return EjercicioViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: EjercicioViewHolder, position: Int) {
        val ejercicio = listaFiltrada[position]

        holder.tvDesc.text = ejercicio.desc
        holder.tvTiempo.text = "${ejercicio.time} s"
        holder.tvCompletado.text = holder.itemView.context.getString(
            if (idsCompletados.contains(ejercicio.id)) R.string.simbolo_completado
            else R.string.simbolo_no_completado
        )

        holder.itemView.setOnClickListener {
            onClickEjercicio(ejercicio)
        }
    }

    override fun getItemCount(): Int = listaFiltrada.size

    @SuppressLint("NotifyDataSetChanged")
    fun filtrar(texto: String): Boolean {
        if (texto.isBlank()) {
            listaFiltrada = listaCompleta
            notifyDataSetChanged()
            return true
        }

        val resultados = listaCompleta.filter { ejercicio ->
            ejercicio.type.contains(texto, ignoreCase = true) ||
                    ejercicio.desc.contains(texto, ignoreCase = true)
        }

        return if (resultados.isEmpty()) {
            // No vaciamos la lista para evitar mostrar la pantalla en blanco
            false
        } else {
            listaFiltrada = resultados
            notifyDataSetChanged()
            true
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun actualizarCompletados(nuevosIds: Set<Int>){
        idsCompletados = nuevosIds
        notifyDataSetChanged()
    }
    @SuppressLint("NotifyDataSetChanged")
    fun actualizarLista(nuevaLista: List<Ejercicio>){
        listaCompleta = nuevaLista
        listaFiltrada = nuevaLista
        notifyDataSetChanged()
    }
}