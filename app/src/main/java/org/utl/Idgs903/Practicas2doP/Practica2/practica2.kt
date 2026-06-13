package org.utl.Idgs903.Practicas2doP.Practica2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.utl.Idgs903.Practicas2doP.R
import kotlin.math.sqrt

class practica2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practica2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val Lado1 = findViewById<EditText>(R.id.Lado1)
        val Lado2 = findViewById<EditText>(R.id.Lado2)
        val Lado3 = findViewById<EditText>(R.id.Lado3)
        val btnCalTeorema = findViewById<Button>(R.id.btnCalTeorema)

        btnCalTeorema.setOnClickListener {

            val a = Lado1.text.toString().toDouble()
            val b = Lado2.text.toString().toDouble()
            val c = Lado3.text.toString().toDouble()

            if ((a + b > c) && (a + c > b) && (b + c > a)) {
                val s = (a + b + c) / 2
                val area = sqrt(s * (s - a) * (s - b) * (s - c))

                val intent = Intent(this, AreaActivity::class.java)
                intent.putExtra("area", area)
                startActivity(intent)
            }
        }
    }
}