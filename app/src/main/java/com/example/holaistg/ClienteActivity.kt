package com.example.holaistg

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ClienteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cliente)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etTelefono = findViewById<EditText>(R.id.etTelefono)
        val spCiudad = findViewById<Spinner>(R.id.spCiudad)
        val cbActivo = findViewById<CheckBox>(R.id.cbActivo)

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            val resumen = "${etNombre.text} · ${etTelefono.text} · ${spCiudad.selectedItem} · activo=${cbActivo.isChecked}"
            Log.d("Cliente", resumen)
            Toast.makeText(this, resumen, Toast.LENGTH_LONG).show()
        }
        findViewById<Button>(R.id.btnCancelar).setOnClickListener { finish() }
    }
}