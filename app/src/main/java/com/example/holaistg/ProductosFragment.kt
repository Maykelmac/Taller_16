package com.example.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProductosFragment : Fragment(R.layout.fragment_productos) {

    // Las vistas se buscan aquí: en onViewCreated la vista ya existe
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("FRAG", "ProductosFragment: onViewCreated")

        val tvLista = view.findViewById<TextView>(R.id.tvLista)
        tvLista.text = Datos.productos.joinToString("\n") { "• $it" }
    }

    override fun onDestroyView() {
        Log.d("FRAG", "ProductosFragment: onDestroyView")
        super.onDestroyView()
    }
}
