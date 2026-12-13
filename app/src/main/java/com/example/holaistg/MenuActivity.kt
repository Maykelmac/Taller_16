package com.example.holaistg

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            // El borde inferior lo maneja la BottomNavigationView (evita doble margen)
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        // El NavHostFragment del layout carga nav_graph.xml y muestra el startDestination.
        val navHost = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHost.navController

        // NavigationUI empareja cada ítem del menú con el destino que tiene el mismo id.
        findViewById<BottomNavigationView>(R.id.barra_inferior)
            .setupWithNavController(navController)
    }
}
