package com.example.idgs905_baseandroid

import com.example.idgs905_baseandroid.Ejemplo1.ejemplo1
import com.example.idgs905_baseandroid.Ejemplo2.ResultActivity
import com.example.idgs905_baseandroid.Ejemplo2.Ejemplo2Activity
import com.example.idgs905_baseandroid.DistanciaDosPuntos.DistaciaDosPuntos
import com.example.idgs905_baseandroid.SumaVeces.SumaVecesActivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.idgs905_baseandroid.ExamenResistencia.ExamenResistencia

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnEjemplo1 = findViewById<Button>(R.id.btn1)
        val btnDistancia = findViewById<Button>(R.id.btnDistancia)
        val btnEjemplo2 = findViewById<Button>(R.id.btn2)
        val btnSumaVeces = findViewById<Button>(R.id.btnSumaVeces)
        val btnExamenResistencia = findViewById<Button>(R.id.btnExamenResistencia)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnEjemplo1.setOnClickListener { navegateToEjemplo1() }
        btnDistancia.setOnClickListener { navegateToDistancia() }
        btnEjemplo2.setOnClickListener { navegateToEjemplo2() }
        btnSumaVeces.setOnClickListener { navegateToSumaVeces() }
        btnExamenResistencia.setOnClickListener { navegateToExamenResistencia() }
    }

    fun navegateToEjemplo1(){
        val intent = Intent(this, ejemplo1::class.java)
        startActivity(intent)
    }

    fun navegateToDistancia(){
        val intent = Intent(this, DistaciaDosPuntos::class.java)
        startActivity(intent)
    }

    fun navegateToEjemplo2(){
        val intent = Intent(this, Ejemplo2Activity::class.java)
        startActivity(intent)
    }

    fun navegateToSumaVeces(){
        val intent = Intent(this, SumaVecesActivity::class.java)
        startActivity(intent)
    }

    fun navegateToExamenResistencia(){
        val intent = Intent( this, ExamenResistencia::class.java)
        startActivity(intent)
    }
}