package com.example.idgs903temasbas.Ejemplo2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.idgs903temasbas.R

class SaludoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_saludo)

        // 1. Enlazamos los componentes de tu XML con las variables
        val edtName = findViewById<EditText>(R.id.edtName)
        val btnStart = findViewById<Button>(R.id.btnStart)

        // 2. Listener del botón para enviar el nombre a la siguiente Activity
        btnStart.setOnClickListener {
            val name = edtName.text.toString()

            // Creamos el Intent apuntando al package 903
            val intent = Intent(this, ResultadoActivity::class.java)
            intent.putExtra("USER_NAME", name)
            startActivity(intent)
        }

        // 3. Control de los márgenes del sistema (EdgeToEdge) al final para mantener el orden
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}