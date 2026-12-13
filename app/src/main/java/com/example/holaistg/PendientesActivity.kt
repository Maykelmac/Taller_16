package com.example.holaistg

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PendientesActivity : AppCompatActivity() {

    // A) Lista de pendientes: cambia los textos por los tuyos
    private val pendientes = mutableListOf(
        "Tarea 1",
        "Tarea 2",
        "Tarea 3"
    )

    // B) Adaptador: le daremos valor más adelante
    private lateinit var adaptador: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pendientes)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // C) Aquí irán las vistas
        val etPendiente = findViewById<EditText>(R.id.etPendiente)
        val btnAgregar = findViewById<Button>(R.id.btnAgregar)
        val lvPendientes = findViewById<ListView>(R.id.lvPendientes)
        val tvVacio = findViewById<TextView>(R.id.tvVacio)

        adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, pendientes)
        lvPendientes.adapter = adaptador
        lvPendientes.emptyView = tvVacio
        btnAgregar.setOnClickListener {
            val texto = etPendiente.text.toString().trim()

            if (texto.isEmpty()) {
                etPendiente.error = getString(R.string.error_pendiente_vacio)

            } else {
                // 3. agrega y limpia
                adaptador.add(texto)
                etPendiente.text.clear()
            }
        }
        lvPendientes.setOnItemClickListener { _, _, position, _ ->
            val p = adaptador.getItem(position)

            Toast.makeText(this, getString(R.string.elegiste, p), Toast.LENGTH_SHORT).show()

            }
        lvPendientes.setOnItemLongClickListener { _, _, position, _ ->
            adaptador.remove(adaptador.getItem(position))
            true
        }

    }
}