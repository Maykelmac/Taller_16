package com.example.holaistg

import androidx.fragment.app.Fragment

// Fragment ESTÁTICO: solo infla su layout. Lo crea el FragmentContainerView
// de activity_menu.xml gracias a android:name; la Activity no tiene código para él.
class EncabezadoFragment : Fragment(R.layout.fragment_encabezado)
