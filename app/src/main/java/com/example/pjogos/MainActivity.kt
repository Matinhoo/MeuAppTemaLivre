package com.example.pjogos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var txtResultado: TextView
    private lateinit var edtTime: EditText
    private lateinit var btnMostrarPlacar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        txtResultado = findViewById(R.id.txtResultado)
        edtTime = findViewById(R.id.edtTime)
        btnMostrarPlacar = findViewById(R.id.btnMostrarPlacar)

        btnMostrarPlacar.setOnClickListener {

            var time = edtTime.text.toString()

            if (time == "") {

                Toast.makeText(this, "Digite o nome do time!", Toast.LENGTH_SHORT).show()

            } else {

                txtResultado.text = "Placar do " + time + ": 0 x 0"

                Toast.makeText(this, "Placar exibido com sucesso!", Toast.LENGTH_SHORT).show()

                edtTime.setText("")
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}