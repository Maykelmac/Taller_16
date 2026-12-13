package com.example.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ProductosFragment : Fragment(R.layout.fragment_productos) {

    // Las vistas se buscan aquí: en onViewCreated la vista ya existe
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("FRAG", "ProductosFragment: onViewCreated")

        val contenedor = view.findViewById<LinearLayout>(R.id.contenedorProductos)

        // Un botón por producto; al tocarlo se navega al detalle con la acción
        // del gráfico y el nombre viaja en el argumento "producto".
        for (nombre in Datos.productos) {
            val boton = Button(requireContext()).apply {
                text = nombre
                isAllCaps = false
                setOnClickListener {
                    findNavController().navigate(
                        R.id.action_productos_to_detalle,
                        bundleOf("producto" to nombre)
                    )
                }
            }
            contenedor.addView(boton)
        }
    }

    override fun onDestroyView() {
        Log.d("FRAG", "ProductosFragment: onDestroyView")
        super.onDestroyView()
    }
}
