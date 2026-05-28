package com.example.idgs905_baseandroid.ExamenResistencia

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.idgs905_baseandroid.R
import kotlin.math.pow

class ExamenResistencia : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_examen_resistencia)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val spinColor1 = findViewById<Spinner>(R.id.spinColor1)
        val spinColor2 = findViewById<Spinner>(R.id.spinColor2)
        val spinColor3 = findViewById<Spinner>(R.id.spinColor3)
        val rbOro = findViewById<RadioButton>(R.id.rbOro)
        val rgTolerancia = findViewById<RadioGroup>(R.id.rgTolerancia)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)

        val txtValorOhm = findViewById<TextView>(R.id.txtValorOhm)
        val txtValorMaximo = findViewById<TextView>(R.id.txtValorMaximo)
        val txtValorMinimo = findViewById<TextView>(R.id.txtValorMinimo)

        val txtColor1 = findViewById<TextView>(R.id.txtColor1)
        val txtColor2 = findViewById<TextView>(R.id.txtColor2)
        val txtColor3 = findViewById<TextView>(R.id.txtColor3)
        val viewTolerancia = findViewById<View>(R.id.viewTolerancia)

        val listaColores = arrayOf(
            "Negro", "Marrón", "Rojo", "Naranja", "Amarillo",
            "Verde", "Azul", "Púrpura", "Gris", "Blanco"
        )

        val codigosHex = arrayOf(
            "#000000", "#8B4513", "#FF0000", "#FF4500", "#FFFF00",
            "#008000", "#0000FF", "#800080", "#808080", "#FFFFFF"
        )

        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listaColores)
        spinColor1.adapter = adaptador
        spinColor2.adapter = adaptador
        spinColor3.adapter = adaptador

        val itemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {

                when (parent?.id) {
                    R.id.spinColor1 -> {
                        txtColor1.text = "$position"
                        txtColor1.setBackgroundColor(Color.parseColor(codigosHex[position]))

                        if (position == 4 || position == 9) txtColor1.setTextColor(Color.BLACK) else txtColor1.setTextColor(Color.WHITE)
                    }
                    R.id.spinColor2 -> {
                        txtColor2.text = "$position"
                        txtColor2.setBackgroundColor(Color.parseColor(codigosHex[position]))
                        if (position == 4 || position == 9) txtColor2.setTextColor(Color.BLACK) else txtColor2.setTextColor(Color.WHITE)
                    }
                    R.id.spinColor3 -> {
                        val valorMultiplicador = 10.0.pow(position.toDouble()).toLong()
                        txtColor3.text = "$valorMultiplicador"
                        txtColor3.setBackgroundColor(Color.parseColor(codigosHex[position]))
                        if (position == 4 || position == 9) txtColor3.setTextColor(Color.BLACK) else txtColor3.setTextColor(Color.WHITE)
                    }
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinColor1.onItemSelectedListener = itemSelectedListener
        spinColor2.onItemSelectedListener = itemSelectedListener
        spinColor3.onItemSelectedListener = itemSelectedListener

        rgTolerancia.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.rbOro) {
                viewTolerancia.setBackgroundColor(Color.parseColor("#FFD700"))
            } else {
                viewTolerancia.setBackgroundColor(Color.parseColor("#C0C0C0"))
            }
        }

        btnCalcular.setOnClickListener {
            val cifra1 = spinColor1.selectedItemPosition
            val cifra2 = spinColor2.selectedItemPosition
            val multiplicadorExponente = spinColor3.selectedItemPosition

            val digitosUnidos = (cifra1 * 10) + cifra2
            val multiplicadorFactor = 10.0.pow(multiplicadorExponente.toDouble())
            val totalOhm = digitosUnidos * multiplicadorFactor

            val porcentaje = if (rbOro.isChecked) 0.05 else 0.10

            val toleranciaCalculada = totalOhm * porcentaje
            val maximo = totalOhm + toleranciaCalculada
            val minimo = totalOhm - toleranciaCalculada

            txtValorOhm.text = "${totalOhm.toLong()}"
            txtValorMaximo.text = "${maximo.toLong()}"
            txtValorMinimo.text = "${minimo.toLong()}"
        }
    }
}