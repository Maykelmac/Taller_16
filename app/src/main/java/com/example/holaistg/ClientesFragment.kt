package com.example.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ClientesFragment : Fragment(R.layout.fragment_clientes) {

    // Las vistas se buscan aquí: en onViewCreated la vista ya existe
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("FRAG", "ClientesFragment: onViewCreated")

        val tvLista = view.findViewById<TextView>(R.id.tvLista)
        tvLista.text = Datos.clientes.joinToString("\n") { "• $it" }
    }

    override fun onDestroyView() {
        Log.d("FRAG", "ClientesFragment: onDestroyView")
        super.onDestroyView()
    }
}
