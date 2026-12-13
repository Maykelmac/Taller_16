package com.example.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetalleFragment : Fragment(R.layout.fragment_detalle) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("FRAG", "DetalleFragment: onViewCreated")

        // Navigation entrega el bundle de navigate(...) como arguments del Fragment
        val producto = requireArguments().getString("producto") ?: ""
        view.findViewById<TextView>(R.id.tvNombre).text = producto
    }
}
