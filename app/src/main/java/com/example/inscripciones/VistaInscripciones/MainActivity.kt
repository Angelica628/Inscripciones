package com.example.inscripciones.VistaInscripciones

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.inscripciones.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        private lateinit var spinnerCarrera: Spinner
        private val carreras = arrayOf("Ingeniería en TI", "Diseño Digital", "Administración")

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_main)

            val etNombre = findViewById<EditText>(R.id.etNombre)
            val etPromedio = findViewById<EditText>(R.id.etPromedio)
            spinnerCarrera = findViewById(R.id.spinnerCarrera)
            val btnEnviar = findViewById<Button>(R.id.btnEnviar)

            spinnerCarrera.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, carreras)

            btnEnviar.setOnClickListener {
                val nombre = etNombre.text.toString()
                val promedio = etPromedio.text.toString().toDoubleOrNull()
                val carrera = spinnerCarrera.selectedItem.toString()

                if (promedio != null) {
                    val intent = Intent(this, ResultadoActivity::class.java)
                    intent.putExtra("nombre", nombre)
                    intent.putExtra("carrera", carrera)
                    intent.putExtra("promedio", promedio)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Promedio inválido", Toast.LENGTH_SHORT).show()
                }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}