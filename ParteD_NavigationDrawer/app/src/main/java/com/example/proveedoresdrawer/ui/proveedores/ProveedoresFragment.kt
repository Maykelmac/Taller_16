package com.example.proveedoresdrawer.ui.proveedores

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.proveedoresdrawer.R
import com.example.proveedoresdrawer.databinding.FragmentProveedoresBinding

// Tarea 16 · Parte D: pantalla Proveedores agregada a la plantilla Navigation Drawer
class ProveedoresFragment : Fragment(R.layout.fragment_proveedores) {

    private val proveedores = listOf(
        "Ferretería El Tornillo", "Distribuidora Andina",
        "Importadora Costa", "Maderas del Guayas"
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentProveedoresBinding.bind(view)
        binding.tvProveedores.text = proveedores.joinToString("\n") { "• $it" }
    }
}
