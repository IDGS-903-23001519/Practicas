package org.utl.Idgs903.Practicas2doP.Practica3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.utl.Idgs903.Practicas2doP.R

class practica3 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practica3)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtPaterno = findViewById<EditText>(R.id.edtPaterno)
        val edtMaterno = findViewById<EditText>(R.id.edtMaterno)
        val edtAnio = findViewById<EditText>(R.id.edtAnio)

        val btnImprimir = findViewById<Button>(R.id.btnImprimir)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val imgSigno = findViewById<ImageView>(R.id.imgSigno)

        btnImprimir.setOnClickListener {

            val nombreCompleto = edtNombre.text.toString() + " " + edtPaterno.text.toString() + " " + edtMaterno.text.toString()
            val anio = edtAnio.text.toString().toInt()
            val edad = 2026 - anio

            val signo = when ((anio - 1900) % 12) {
                0 -> "Rata"
                1 -> "Buey"
                2 -> "Tigre"
                3 -> "Conejo"
                4 -> "Dragón"
                5 -> "Serpiente"
                6 -> "Caballo"
                7 -> "Cabra"
                8 -> "Mono"
                9 -> "Gallo"
                10 -> "Perro"
                else -> "Cerdo"
            }

            txtResultado.text = "Nombre: " + nombreCompleto + "\nEdad: " + edad + "\nSigno: " + signo

            when ((anio - 1900) % 12) {
                0 -> imgSigno.setImageResource(R.drawable.rata)
                1 -> imgSigno.setImageResource(R.drawable.buey)
                2 -> imgSigno.setImageResource(R.drawable.tigre)
                3 -> imgSigno.setImageResource(R.drawable.conejo)
                4 -> imgSigno.setImageResource(R.drawable.dragon)
                5 -> imgSigno.setImageResource(R.drawable.serpiente)
                6 -> imgSigno.setImageResource(R.drawable.caballo)
                7 -> imgSigno.setImageResource(R.drawable.cabra)
                8 -> imgSigno.setImageResource(R.drawable.mono)
                9 -> imgSigno.setImageResource(R.drawable.gallo)
                10 -> imgSigno.setImageResource(R.drawable.perro)
                11 -> imgSigno.setImageResource(R.drawable.cerdo)
            }
        }
    }
}