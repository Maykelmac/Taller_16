package com.example.holaistg

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ContactosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contactos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rv = findViewById<RecyclerView>(R.id.rvContactos)
        rv.layoutManager = LinearLayoutManager(this)   // para la cuadrícula: GridLayoutManager(this, 2)
        rv.adapter = ContactoAdapter(
            Agenda.contactos,
            alTocar = { c ->
                // Parte A: ACTION_DIAL solo abre el marcador (sin permisos)
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + c.telefono))
                startActivity(intent)
            },
            alMantener = { c -> compartirContacto(c) }
        )

        // Parte C
        findViewById<Button>(R.id.btnMapa).setOnClickListener { abrirMapa() }
    }

    // Parte B: ACTION_SEND + selector
    private fun compartirContacto(c: Contacto) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, "${c.nombre} - ${c.telefono}")
        }
        startActivity(Intent.createChooser(intent, getString(R.string.compartir_con)))
    }

    // Parte C: ACTION_VIEW con geo: y manejo de error
    private fun abrirMapa() {
        val uri = Uri.parse("geo:0,0?q=" + Uri.encode("Instituto Superior Tecnológico Guayaquil"))
        try {
            startActivity(Intent(Intent.ACTION_VIEW, uri))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, R.string.sin_app, Toast.LENGTH_LONG).show()
        }
    }
}
