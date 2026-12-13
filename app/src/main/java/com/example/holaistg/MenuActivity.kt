package com.example.holaistg

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // El encabezado es estático (activity_menu.xml): aquí no hay código para él.

        // Solo la primera vez: al girar, el FragmentManager ya restaura el Fragment
        // que estaba visible y no hay que volver a agregarlo (evita duplicados).
        if (savedInstanceState == null) {
            mostrar(ClientesFragment(), pila = false)
        }

        findViewById<Button>(R.id.btnClientes).setOnClickListener { mostrar(ClientesFragment()) }
        findViewById<Button>(R.id.btnProveedores).setOnClickListener { mostrar(ProveedoresFragment()) }
        findViewById<Button>(R.id.btnProductos).setOnClickListener { mostrar(ProductosFragment()) }
    }

    // Reemplaza el contenido dinámico. Con pila = true la transacción se guarda
    // en la pila de retroceso y el botón Atrás vuelve al Fragment anterior.
    private fun mostrar(f: Fragment, pila: Boolean = true) {
        val transaccion = supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.contenedor, f)
        if (pila) {
            transaccion.addToBackStack(null)
        }
        transaccion.commit()
    }
}
