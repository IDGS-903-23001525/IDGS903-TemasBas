package com.example.idgs903temasbas.Ejemplo1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.idgs903temasbas.R

class OperasBasActivity : AppCompatActivity() {

    private lateinit var edtNumero1: EditText
    private lateinit var setNumero2: EditText
    private lateinit var radioGroupOps: RadioGroup
    private lateinit var radSuma: RadioButton
    private lateinit var radResta: RadioButton
    private lateinit var radMulti: RadioButton
    private lateinit var radDiv: RadioButton
    private lateinit var btnCalcular: Button
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_operas_bas)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Enlazamos los componentes
        edtNumero1 = findViewById(R.id.edt1)
        setNumero2 = findViewById(R.id.edt2)
        radioGroupOps = findViewById(R.id.radioGroupOps)
        radSuma = findViewById(R.id.radSuma)
        radResta = findViewById(R.id.radResta)
        radMulti = findViewById(R.id.radMulti)
        radDiv = findViewById(R.id.radDiv)
        btnCalcular = findViewById(R.id.btnCalcular)
        txtResultado = findViewById(R.id.txtResultado)

        // Un solo Listener para el botón principal
        btnCalcular.setOnClickListener {
            // Leemos los números directamente como lo tenías originalmente
            val num1 = Integer.parseInt(edtNumero1.text.toString())
            val num2 = Integer.parseInt(setNumero2.text.toString())

            // Evaluamos cuál RadioButton está seleccionado usando su ID
            when (radioGroupOps.checkedRadioButtonId) {
                R.id.radSuma -> {
                    txtResultado.setText("Resultado: " + (num1 + num2))
                }
                R.id.radResta -> {
                    txtResultado.setText("Resultado: " + (num1 - num2))
                }
                R.id.radMulti -> {
                    txtResultado.setText("Resultado: " + (num1 * num2))
                }
                R.id.radDiv -> {
                    if (num2 != 0) {
                        txtResultado.setText("Resultado: " + (num1 / num2))
                    } else {
                        txtResultado.setText("No se puede dividir entre 0")
                    }
                }
                else -> {
                    txtResultado.setText("Por favor, selecciona una operación")
                }
            }
        }
    }
}