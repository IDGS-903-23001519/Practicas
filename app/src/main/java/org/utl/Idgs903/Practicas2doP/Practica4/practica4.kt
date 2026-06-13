package org.utl.Idgs903.Practicas2doP.Practica4

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.utl.Idgs903.Practicas2doP.R

class practica4 : AppCompatActivity() {

    lateinit var spnBanda1: Spinner
    lateinit var spnBanda2: Spinner
    lateinit var spnMultiplicador: Spinner
    lateinit var txtColor1: TextView
    lateinit var txtColor2: TextView
    lateinit var txtColor3: TextView
    lateinit var rbOro: RadioButton
    lateinit var rbPlata: RadioButton
    lateinit var btnCalcular: Button
    lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practica4)

        spnBanda1 = findViewById(R.id.spnBanda1)
        spnBanda2 = findViewById(R.id.spnBanda2)
        spnMultiplicador = findViewById(R.id.spnMultiplicador)

        txtColor1 = findViewById(R.id.txtColor1)
        txtColor2 = findViewById(R.id.txtColor2)
        txtColor3 = findViewById(R.id.txtColor3)

        rbOro = findViewById(R.id.rbOro)
        rbPlata = findViewById(R.id.rbPlata)

        btnCalcular = findViewById(R.id.btnCalcular)
        txtResultado = findViewById(R.id.txtResultado)

        val colores = arrayOf(
            "Negro",
            "Cafe",
            "Rojo",
            "Naranja",
            "Amarillo",
            "Verde",
            "Azul",
            "Violeta",
            "Gris",
            "Blanco"
        )

        val adapter = object : ArrayAdapter<String>(
            this,
            android.R.layout.simple_spinner_item,
            colores
        ) {
            override fun getView(position: Int, convertView: View?, parent: android.view.ViewGroup): View {
                val view = super.getView(position, convertView, parent)
                (view as TextView).setTextColor(Color.WHITE)
                return view
            }
            override fun getDropDownView(position: Int, convertView: View?, parent: android.view.ViewGroup): View {
                val view = super.getDropDownView(position, convertView, parent)
                (view as TextView).setTextColor(Color.BLACK)
                return view
            }
        }

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spnBanda1.adapter = adapter
        spnBanda2.adapter = adapter
        spnMultiplicador.adapter = adapter

        val coloresVisuales = arrayOf(
            Color.BLACK,
            Color.rgb(139,69,19),
            Color.RED,
            Color.rgb(255,140,0),
            Color.YELLOW,
            Color.GREEN,
            Color.BLUE,
            Color.MAGENTA,
            Color.GRAY,
            Color.WHITE
        )

        spnBanda1.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    txtColor1.setBackgroundColor(
                        coloresVisuales[position]
                    )

                    txtColor1.text = position.toString()

                    if(position == 0 || position == 6 || position == 7){
                        txtColor1.setTextColor(Color.WHITE)
                    }else{
                        txtColor1.setTextColor(Color.BLACK)
                    }
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }

        spnBanda2.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    txtColor2.setBackgroundColor(
                        coloresVisuales[position]
                    )

                    txtColor2.text = position.toString()

                    if(position == 0 || position == 6 || position == 7){
                        txtColor2.setTextColor(Color.WHITE)
                    }else{
                        txtColor2.setTextColor(Color.BLACK)
                    }
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }

        spnMultiplicador.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    txtColor3.setBackgroundColor(
                        coloresVisuales[position]
                    )

                    val valor =
                        Math.pow(10.0, position.toDouble()).toInt()

                    txtColor3.text = valor.toString()

                    if(position == 0 || position == 6 || position == 7){
                        txtColor3.setTextColor(Color.WHITE)
                    }else{
                        txtColor3.setTextColor(Color.BLACK)
                    }
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }

        btnCalcular.setOnClickListener {

            val b1 = spnBanda1.selectedItemPosition
            val b2 = spnBanda2.selectedItemPosition
            val multi = spnMultiplicador.selectedItemPosition

            val ohm =
                ((b1 * 10) + b2) *
                        Math.pow(10.0, multi.toDouble())

            var porcentaje: Double

            if (rbOro.isChecked) {
                porcentaje = 5.0
            } else {
                porcentaje = 10.0
            }

            val minimo =
                ohm - (ohm * porcentaje / 100)

            val maximo =
                ohm + (ohm * porcentaje / 100)

            txtResultado.text =
                "Ohm: " + ohm + " Ω" +
                        "\nMinimo: " + minimo + " Ω" +
                        "\nMaximo: " + maximo + " Ω"
        }
    }
}