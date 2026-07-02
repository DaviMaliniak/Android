package com.example.lista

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
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val txtTitulo = findViewById<TextView>(R.id.textView)
        val editNomeLembrete = findViewById<EditText>(R.id.editTextText)
        val btnCriar = findViewById<Button>(R.id.button)


        btnCriar.setOnClickListener { val nomeLembrete = editNomeLembrete.text.toString().trim()

            if (nomeLembrete.isEmpty()) {
                Toast.makeText(this, "Por favor, preencha o campo corretamente!", Toast.LENGTH_SHORT).show()
            } else {

                txtTitulo.text = "Proximo lembrete: $nomeLembrete!"


                Toast.makeText(this, "Lembrete '$nomeLembrete' criado com sucesso!", Toast.LENGTH_LONG).show()


                editNomeLembrete.text.clear()
            }
        } }
}