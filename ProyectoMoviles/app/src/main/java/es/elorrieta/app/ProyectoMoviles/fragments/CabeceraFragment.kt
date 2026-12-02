package es.elorrieta.app.ProyectoMoviles.fragments

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import es.elorrieta.app.ProyectoMoviles.activities.AnnadirWorkout
import es.elorrieta.app.ProyectoMoviles.utilities.AppSession
import es.elorrieta.app.ProyectoMoviles.activities.Ejercicio
import es.elorrieta.app.ProyectoMoviles.activities.Ejercicios
import es.elorrieta.app.ProyectoMoviles.activities.Perfil
import es.elorrieta.app.ProyectoMoviles.R
import es.elorrieta.app.ProyectoMoviles.activities.Workouts

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [cabeceraFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class cabeceraFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_cabecera, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val appSes = requireActivity().application as AppSession
        val perbtn = view.findViewById<ImageButton>(R.id.btnPerfil)

        perbtn.setOnClickListener {
            val intent = Intent(requireContext(), Perfil::class.java)
            startActivity(intent)
        }
        val bitmap = BitmapFactory.decodeFile(appSes.usuActual?.img)
        if (bitmap != null) {
            perbtn.setImageBitmap(bitmap)
        } else {
            perbtn.setImageResource(R.drawable.perfil)
        }
        val title = when (requireActivity()) {
            is Workouts -> getString(R.string.workouts)
            is Ejercicios -> getString(R.string.ejercicios)
            is Ejercicio -> getString(R.string.detalle_ejercicio)
            is AnnadirWorkout -> getString(R.string.a_adir_workout)
            else -> getString(R.string.mi_aplicaci_n)
        }
        view.findViewById<TextView>(R.id.tvPantallaNombre).text = title

        view.findViewById<TextView>(R.id.tvNivelCabecera).text = getString(R.string.nivel, appSes.usuActual?.lvl)
    }


    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment cabeceraFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            cabeceraFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
    @SuppressLint("SetTextI18n")
    override fun onResume() {
        super.onResume()
        val appSes = requireActivity().application as AppSession
        view?.findViewById<TextView>(R.id.tvNivelCabecera)?.text = "nivel: ${appSes.usuActual?.lvl}"
        val perbtn = view?.findViewById<ImageButton>(R.id.btnPerfil)
        val bitmap = BitmapFactory.decodeFile(appSes.usuActual?.img)
        if (bitmap != null) {
            perbtn?.setImageBitmap(bitmap)
        } else {
            perbtn?.setImageResource(R.drawable.perfil)
        }
    }
}