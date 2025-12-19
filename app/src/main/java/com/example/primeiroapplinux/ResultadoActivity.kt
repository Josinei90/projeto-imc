package com.example.primeiroapplinux

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultadoActivity : AppCompatActivity() {

    lateinit var textAltura : TextView
    lateinit var textPeso : TextView
    lateinit var textResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        textAltura = findViewById(R.id.textAltura)
        textPeso = findViewById(R.id.textPeso)
        textResultado = findViewById(R.id.textResultado)

        val bundle = intent.extras

        if (bundle != null){

            val peso = bundle.getDouble("peso")
            val altura = bundle.getDouble("altura")

            textAltura.text = "Altura informada ${altura}m"
            textPeso.text ="Peso informado ${peso} kg"

            val resultado = peso / (altura * altura)

            val imc = if (resultado < 18.5){
                "Baixo"
            } else if (resultado in 18.5..24.9){
                "Normal"

            } else if (resultado in 25.0..29.9){

                "Sobrepeso"

            } else if (resultado in 30.0..39.9){

                "Obesidade"
            } else {
                "SuperGordo"
            }

            textResultado.text = imc
        }


    }
}