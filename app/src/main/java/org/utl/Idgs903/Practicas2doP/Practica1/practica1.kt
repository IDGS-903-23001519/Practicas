package org.utl.Idgs903.Practicas2doP.Practica1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.utl.Idgs903.Practicas2doP.R
import kotlin.math.sqrt

class practica1 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practica1)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right,systemBars.bottom)
            insets
        }

        val edt1 = findViewById<EditText>(R.id.edt1)
        val edt2 = findViewById<EditText>(R.id.edt2)
        val edt3 = findViewById<EditText>(R.id.edt3)
        val edt4 = findViewById<EditText>(R.id.edt4)
        val btnCal = findViewById<Button>(R.id.btnCal)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        btnCal.setOnClickListener {
            val x1 = edt1.text.toString().toDouble()
            val y1 = edt2.text.toString().toDouble()
            val x2 = edt3.text.toString().toDouble()
            val y2 = edt4.text.toString().toDouble()

            val distancia = sqrt(((x2 - x1) * (x2 - x1)) + ((y2 - y1) * (y2 - y1)))

            txtResultado.text = "Resultado: " + distancia
        }
    }
}