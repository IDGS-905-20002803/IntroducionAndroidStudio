package com.example.idgs905_baseandroid

import com.example.idgs905_baseandroid.Ejemplo1.ejemplo1
// Importamos la nueva actividad para que el Intent la reconozca
import com.example.idgs905_baseandroid.DistanciaDosPuntos.DistaciaDosPuntos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val btnEjemplo1 = findViewById<Button>(R.id.btn1)

        val btnDistancia = findViewById<Button>(R.id.btnDistancia)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnEjemplo1.setOnClickListener { navegateToEjemplo1() }

        btnDistancia.setOnClickListener { navegateToDistancia() }
    }

    fun navegateToEjemplo1(){
        val intent = Intent(this, ejemplo1::class.java)
        startActivity(intent)
    }

    fun navegateToDistancia(){
        val intent = Intent(this, DistaciaDosPuntos::class.java)
        startActivity(intent)
    }
}