package es.elorrieta.app.ProyectoMoviles

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import org.w3c.dom.Text

class EjerciciosAdapter (
    private var listaCompleta: List<Ejercicio>,
    private var idsCompletados: Set<Int>,
    private var onclickEjercicio: (Ejercicio) -> Unit
) : RecyclerView.Adapter<EjerciciosAdapter.EjercicioViewHolder>(){

    private var listaFiltrada: List<Ejercicio> = listaCompleta

    class EjercicioViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDesc: TextView = view.findViewById<TextView>(R.id.tvDescripcionEje)
        val tvTiempo: TextView = view.findViewById<TextView>(R.id.tvTiempoEjercicio)
        val cbCompletado: CheckBox = view.findViewById<CheckBox>(R.id.cbCompletado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EjercicioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ejercicio,parent,false)
        return EjercicioViewHolder(view)
    }

    override fun onBindViewHolder(holder: EjercicioViewHolder, position: Int) {
        val ejercicio = listaFiltrada[position]
        holder.tvDesc.text = ejercicio.description

    }
}
