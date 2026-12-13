package com.example.holaistg

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment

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

        // El NavHostFragment del layout carga nav_graph.xml y muestra el startDestination
        // (Clientes). Ya no hace falta if (savedInstanceState == null) ni la función mostrar.
        val navHost = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHost.navController

        // Paso intermedio: los botones navegan por id de destino (en la Parte B
        // se reemplazan por la barra inferior).
        findViewById<Button>(R.id.btnClientes).setOnClickListener { navController.navigate(R.id.clientesFragment) }
        findViewById<Button>(R.id.btnProveedores).setOnClickListener { navController.navigate(R.id.proveedoresFragment) }
        findViewById<Button>(R.id.btnProductos).setOnClickListener { navController.navigate(R.id.productosFragment) }
    }
}
