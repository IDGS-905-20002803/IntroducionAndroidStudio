package com.example.idgs905_baseandroid.SumaVeces

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.idgs905_baseandroid.R

class SumaVecesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_suma_veces)

        val edtNumero = findViewById<EditText>(R.id.edtNumero)
        val edtVeces = findViewById<EditText>(R.id.edtVeces)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)

        btnCalcular.setOnClickListener {
            val strNum = edtNumero.text.toString()
            val strVeces = edtVeces.text.toString()

            if (strNum.isEmpty() || strVeces.isEmpty()) {
                Toast.makeText(this, "Por favor, llena todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                val numero = Integer.parseInt(strNum)
                val veces = Integer.parseInt(strVeces)

                val resultado = numero * veces

                 var operacionDesglosada = ""

                for (i in 1..veces) {
                    if (i == veces) {
                        operacionDesglosada = operacionDesglosada + "$numero"
                    } else {
                        operacionDesglosada = operacionDesglosada + "$numero + "
                    }
                }

                val intent = Intent(this, SumaResultActivity::class.java)
                intent.putExtra("EXTRA_VECES", strVeces)
                intent.putExtra("EXTRA_RESULTADO", resultado.toString())
                intent.putExtra("EXTRA_OPERACION", operacionDesglosada)
                startActivity(intent)
            }
        }
    }
}