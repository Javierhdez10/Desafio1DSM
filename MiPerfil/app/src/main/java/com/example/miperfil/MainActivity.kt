package com.example.miperfil

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnIniciar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnIniciar = findViewById(R.id.btnIniciar)

        btnIniciar.setOnClickListener {
            // Navegar a la Activity de Registro
            val intent = Intent(this, RegistroActivity::class.java)
            startActivity(intent)
        }
    }
}