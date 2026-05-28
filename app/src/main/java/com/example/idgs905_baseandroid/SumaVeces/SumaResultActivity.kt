package com.example.idgs905_baseandroid.SumaVeces

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.idgs905_baseandroid.R

class SumaResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_suma_result)

        val txtFinal = findViewById<TextView>(R.id.txtFinal)

        val veces = intent.extras?.getString("EXTRA_VECES").orEmpty()
        val resultado = intent.extras?.getString("EXTRA_RESULTADO").orEmpty()
        val operacion = intent.extras?.getString("EXTRA_OPERACION").orEmpty()

         txtFinal.text = "$operacion = $resultado"
    }
}