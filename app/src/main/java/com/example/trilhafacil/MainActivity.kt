package com.example.trilhafacil

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val txtTitulo = findViewById<TextView>(R.id.textView)
        val editNomeTrilha = findViewById<EditText>(R.id.textInputEditText)
        val btnPlanejar = findViewById<Button>(R.id.btnPlanejar)


        btnPlanejar.setOnClickListener {
            val nomeTrilha = editNomeTrilha.text.toString().trim()

            // Corrigido de nomeTrinha para nomeTrilha
            if(nomeTrilha.isEmpty()){
                Toast.makeText(this, "Por favor, digite o nome da trilha.", Toast.LENGTH_LONG).show()
            } else {
                txtTitulo.text = "Próxima aventura: $nomeTrilha"
            }
        }
    }
}