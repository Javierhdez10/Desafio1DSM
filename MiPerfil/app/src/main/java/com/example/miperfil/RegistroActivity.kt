package com.example.miperfil

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class RegistroActivity : AppCompatActivity() {

    // Variables del formulario
    private lateinit var etNombres: EditText
    private lateinit var etCorreo: EditText
    private lateinit var etTelefono: EditText
    private lateinit var etFecha: EditText
    private lateinit var etDireccion: EditText

    // Botones
    private lateinit var btnTomarFoto: Button
    private lateinit var btnGuardar: Button
    private lateinit var btnLimpiar: Button

    // TextViews
    private lateinit var tvEstadoCamara: TextView
    private lateinit var tvMensaje: TextView

    // Variable para saber si el permiso fue concedido
    private var permisoCamaraConcedido = false
    private val CODIGO_SOLICITUD_CAMARA = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        // Inicializar vistas
        inicializarVistas()

        // Verificar permiso de cámara
        verificarPermisoCamara()

        // Configurar listeners
        configurarListeners()
    }

    private fun inicializarVistas() {
        etNombres = findViewById(R.id.etNombres)
        etCorreo = findViewById(R.id.etCorreo)
        etTelefono = findViewById(R.id.etTelefono)
        etFecha = findViewById(R.id.etFecha)
        etDireccion = findViewById(R.id.etDireccion)

        btnTomarFoto = findViewById(R.id.btnTomarFoto)
        btnGuardar = findViewById(R.id.btnGuardar)
        btnLimpiar = findViewById(R.id.btnLimpiar)

        tvEstadoCamara = findViewById(R.id.tvEstadoCamara)
        tvMensaje = findViewById(R.id.tvMensaje)
    }

    private fun configurarListeners() {
        // Botón Tomar Foto
        btnTomarFoto.setOnClickListener {
            if (permisoCamaraConcedido) {
                tvEstadoCamara.text = "📷 Cámara disponible ✅"
                tvEstadoCamara.setBackgroundColor(
                    ContextCompat.getColor(this, android.R.color.holo_green_light)
                )
                Toast.makeText(this, getString(R.string.camara_disponible), Toast.LENGTH_SHORT).show()
            } else {
                verificarPermisoCamara()
            }
        }

        // Botón Guardar
        btnGuardar.setOnClickListener {
            guardarPerfil()
        }

        // Botón Limpiar
        btnLimpiar.setOnClickListener {
            limpiarFormulario()
        }
    }

    // ============================================
    // PERMISOS DE CÁMARA
    // ============================================
    private fun verificarPermisoCamara() {
        when {
            // Permiso ya concedido
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> {
                permisoCamaraConcedido = true
                tvEstadoCamara.text = "📷 Permiso concedido ✅"
                tvEstadoCamara.setBackgroundColor(
                    ContextCompat.getColor(this, android.R.color.holo_green_light)
                )
                btnTomarFoto.isEnabled = true
            }
            // Mostrar explicación (usuario ya negó antes)
            ActivityCompat.shouldShowRequestPermissionRationale(
                this,
                Manifest.permission.CAMERA
            ) -> {
                mostrarDialogoExplicativo()
            }
            // Primera vez o "No volver a preguntar"
            else -> {
                solicitarPermisoCamara()
            }
        }
    }

    private fun mostrarDialogoExplicativo() {
        AlertDialog.Builder(this)
            .setTitle("Permiso requerido")
            .setMessage(getString(R.string.permiso_camara_requerido))
            .setPositiveButton("OK") { _, _ ->
                solicitarPermisoCamara()
            }
            .setNegativeButton("Cancelar", null)
            .create()
            .show()
    }

    private fun solicitarPermisoCamara() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.CAMERA),
            CODIGO_SOLICITUD_CAMARA
        )
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == CODIGO_SOLICITUD_CAMARA) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                permisoCamaraConcedido = true
                tvEstadoCamara.text = "📷 Permiso concedido ✅"
                tvEstadoCamara.setBackgroundColor(
                    ContextCompat.getColor(this, android.R.color.holo_green_light)
                )
                btnTomarFoto.isEnabled = true
                Toast.makeText(this, getString(R.string.permiso_camara_concedido), Toast.LENGTH_SHORT).show()
            } else {
                permisoCamaraConcedido = false
                tvEstadoCamara.text = "📷 Permiso denegado ❌"
                tvEstadoCamara.setBackgroundColor(
                    ContextCompat.getColor(this, android.R.color.holo_red_light)
                )
                btnTomarFoto.isEnabled = false
                Toast.makeText(this, getString(R.string.permiso_camara_denegado), Toast.LENGTH_SHORT).show()
            }
        }
    }

    // ============================================
    // GUARDAR PERFIL (Validaciones)
    // ============================================
    private fun guardarPerfil() {
        // Obtener datos
        val nombres = etNombres.text.toString().trim()
        val correo = etCorreo.text.toString().trim()
        val telefono = etTelefono.text.toString().trim()
        val fecha = etFecha.text.toString().trim()
        val direccion = etDireccion.text.toString().trim()

        // 1. Verificar campos vacíos
        if (nombres.isEmpty() || correo.isEmpty() || telefono.isEmpty() ||
            fecha.isEmpty() || direccion.isEmpty()) {
            tvMensaje.text = getString(R.string.error_campos_vacios)
            tvMensaje.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
            return
        }

        // 2. Validar correo
        if (!correo.contains("@") || !correo.contains(".")) {
            tvMensaje.text = getString(R.string.error_correo_invalido)
            tvMensaje.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
            return
        }

        // 3. Validar teléfono (mínimo 8 dígitos, solo números)
        if (telefono.length < 8 || !telefono.all { it.isDigit() }) {
            tvMensaje.text = getString(R.string.error_telefono)
            tvMensaje.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
            return
        }

        // 4. Validar fecha (formato DD/MM/AAAA)
        val fechaRegex = Regex("^\\d{2}\\d{2}\\d{4}$")
        if (!fechaRegex.matches(fecha)) {
            tvMensaje.text = getString(R.string.error_fecha)
            tvMensaje.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
            return
        }

        // 5. Si todo está correcto
        tvMensaje.text = getString(R.string.registro_exitoso)
        tvMensaje.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_green_light))

        // Crear Bundle con los datos para enviar a la siguiente Activity
        val bundle = Bundle().apply {
            putString("NOMBRES", nombres)
            putString("CORREO", correo)
            putString("TELEFONO", telefono)
            putString("FECHA", fecha)
            putString("DIRECCION", direccion)
            putBoolean("FOTO", permisoCamaraConcedido)
        }

        // Navegar a PerfilActivity
        val intent = Intent(this, PerfilActivity::class.java)
        intent.putExtras(bundle)
        startActivity(intent)
    }

    // ============================================
    // LIMPIAR FORMULARIO
    // ============================================
    private fun limpiarFormulario() {
        etNombres.text.clear()
        etCorreo.text.clear()
        etTelefono.text.clear()
        etFecha.text.clear()
        etDireccion.text.clear()
        tvMensaje.text = ""
        etNombres.requestFocus()
        Toast.makeText(this, " Formulario limpiado", Toast.LENGTH_SHORT).show()
    }
}