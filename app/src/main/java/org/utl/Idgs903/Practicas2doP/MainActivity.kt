package org.utl.Idgs903.Practicas2doP

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.utl.Idgs903.Practicas2doP.Practica1.practica1
import org.utl.Idgs903.Practicas2doP.Practica2.practica2
import org.utl.Idgs903.Practicas2doP.Practica3.practica3
import org.utl.Idgs903.Practicas2doP.Practica4.practica4
import org.utl.Idgs903.Practicas2doP.Practica5.practica5

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnPractica1 =findViewById<Button>(R.id.btn1)
        val btnPractica2 =findViewById<Button>(R.id.btn2)
        val btnPractica3 =findViewById<Button>(R.id.btn3)
        val btnPractica4 =findViewById<Button>(R.id.btn4)
        val btnPractica5 =findViewById<Button>(R.id.btn5)

        btnPractica1.setOnClickListener{ navegaTobtnPractica1() }
        btnPractica2.setOnClickListener{ navegaTobtnPractica2() }
        btnPractica3.setOnClickListener { navegaTobtnPractica3() }
        btnPractica4.setOnClickListener { navegaTobtnPractica4() }
        btnPractica5.setOnClickListener { navegaTobtnPractica5() }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun navegaTobtnPractica1(){
        val intent= Intent(this, practica1::class.java)
        startActivity(
            intent
        )
    }

    fun navegaTobtnPractica2(){
        val intent= Intent(this, practica2::class.java)
        startActivity(
            intent
        )
    }

    fun navegaTobtnPractica3(){
        val intent= Intent(this, practica3::class.java)
        startActivity(
            intent
        )
    }

    fun navegaTobtnPractica4(){
        val intent= Intent(this, practica4::class.java)
        startActivity(
            intent
        )
    }

    fun navegaTobtnPractica5(){
        val intent= Intent(this, practica5::class.java)
        startActivity(
            intent
        )
    }



}