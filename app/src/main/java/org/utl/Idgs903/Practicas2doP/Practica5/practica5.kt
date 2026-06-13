package org.utl.Idgs903.Practicas2doP.Practica5

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.utl.Idgs903.Practicas2doP.R

class practica5 : AppCompatActivity() {

    lateinit var edtNombre: EditText
    lateinit var edtCompradores: EditText
    lateinit var edtBoletos: EditText
    lateinit var rbSi: RadioButton
    lateinit var rbNo: RadioButton
    lateinit var btnProcesar: Button
    lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practica5)

        edtNombre = findViewById(R.id.edtNombre)
        edtCompradores = findViewById(R.id.edtCompradores)
        edtBoletos = findViewById(R.id.edtBoletos)
        rbSi = findViewById(R.id.rbSi)
        rbNo = findViewById(R.id.rbNo)
        btnProcesar = findViewById(R.id.btnProcesar)
        txtResultado = findViewById(R.id.txtResultado)

        btnProcesar.setOnClickListener {

            val nombre = edtNombre.text.toString()
            val compradores = edtCompradores.text.toString().toInt()
            val boletos = edtBoletos.text.toString().toInt()
            val maximo = compradores * 7

            if (boletos > maximo) {

                txtResultado.text =
                    "Solo puedes comprar máximo " +
                            maximo + " boletos"

            } else {
                var total = boletos * 12.0

                if (boletos > 5) {
                    total = total - (total * 0.15)

                } else if (boletos >= 3) {
                    total = total - (total * 0.10)
                }

                if (rbSi.isChecked) {
                    total = total - (total * 0.10)
                }
                txtResultado.text =
                    "Cliente: " + nombre +
                            "\nBoletos: " + boletos +
                            "\nTotal a pagar: $" + total
            }
        }
    }
}