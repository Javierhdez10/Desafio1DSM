package com.example.miperfil

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PerfilActivity : AppCompatActivity() {

    private lateinit var tvNombres: TextView
    private lateinit var tvCorreo: TextView
    private lateinit var tvTelefono: TextView
    private lateinit var tvFecha: TextView
    private lateinit var tvDireccion: TextView
    private lateinit var tvFoto: TextView

    private lateinit var btnRegresar: Button
    private lateinit var btnNuevoPerfil: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        // Inicializar vistas
        tvNombres = findViewById(R.id.tvNombres)
        tvCorreo = findViewById(R.id.tvCorreo)
        tvTelefono = findViewById(R.id.tvTelefono)
        tvFecha = findViewById(R.id.tvFecha)
        tvDireccion = findViewById(R.id.tvDireccion)
        tvFoto = findViewById(R.id.tvFoto)

        btnRegresar = findViewById(R.id.btnRegresar)
        btnNuevoPerfil = findViewById(R.id.btnNuevoPerfil)

        // Recibir datos del Bundle
        val bundle = intent.extras
        if (bundle != null) {
            tvNombres.text = " Nombres: ${bundle.getString("NOMBRES", "No disponible")}"
            tvCorreo.text = " Correo: ${bundle.getString("CORREO", "No disponible")}"
            tvTelefono.text = " Teléfono: ${bundle.getString("TELEFONO", "No disponible")}"
            tvFecha.text = " Fecha nacimiento: ${bundle.getString("FECHA", "No disponible")}"
            tvDireccion.text = " Dirección: ${bundle.getString("DIRECCION", "No disponible")}"

            val tieneFoto = bundle.getBoolean("FOTO", false)
            tvFoto.text = if (tieneFoto) {
                " Foto:  Disponible"
            } else {
                " Foto:  No disponible"
            }
        }

        // Configurar listeners
        btnRegresar.setOnClickListener {
            // Volver a MainActivity (pantalla de bienvenida)
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }

        btnNuevoPerfil.setOnClickListener {
            // Ir a RegistroActivity para crear un nuevo perfil
            val intent = Intent(this, RegistroActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}