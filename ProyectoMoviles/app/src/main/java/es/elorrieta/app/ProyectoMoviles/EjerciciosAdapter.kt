package es.elorrieta.app.ProyectoMoviles

import android.view.View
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
        val tvTiempo: TextView = view.findViewById<TextView>(R.id.tv)
    }
}
