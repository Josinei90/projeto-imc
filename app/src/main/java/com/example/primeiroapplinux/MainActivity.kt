package com.example.primeiroapplinux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    lateinit var inputPeso : TextInputLayout
    lateinit var editPeso : EditText

    lateinit var inputAltura : TextInputLayout
    lateinit var editAltura : EditText

    lateinit var btnCalcular : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        inputAltura = findViewById(R.id.textInputAltura)
        editAltura = findViewById(R.id.editAltura)

        inputPeso = findViewById(R.id.textInputPeso)
        editPeso = findViewById(R.id.editPeso)

        btnCalcular = findViewById(R.id.btnCalcular)
        btnCalcular.setOnClickListener {

            val peso = editPeso.text.toString()
            val altura = editAltura.text.toString()


            val intent = Intent(this, ResultadoActivity::class.java)

            if (peso.isNotEmpty() && altura.isNotEmpty()){

                intent.putExtra("peso", peso.toDouble())
                intent.putExtra("altura", altura.toDouble())
            }

            /*intent.extras("peso", peso)
            intent.extras("altura", altura)*/

            startActivity(intent)
        }


    }
}