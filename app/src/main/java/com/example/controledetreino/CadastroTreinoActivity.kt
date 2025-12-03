package com.example.controledetreino

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CadastroTreinoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro_treino)

        val inputNome = findViewById<EditText>(R.id.inputNomeTreino)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarTreino)
        val btnVoltar = findViewById<Button>(R.id.btnVoltarTreino)

        btnVoltar.setOnClickListener {
            finish()
        }

        btnSalvar.setOnClickListener {
            val nome = inputNome.text.toString()

            if (nome.isNotEmpty()) {
                if (Dados.listaExercicios.containsKey(nome)) {
                    Toast.makeText(this, "Esse treino já existe!", Toast.LENGTH_SHORT).show()
                } else {
                    Dados.listaExercicios[nome] = mutableListOf()
                    Toast.makeText(this, "Treino criado com sucesso!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            } else {
                Toast.makeText(this, "Digite um nome para o treino", Toast.LENGTH_SHORT).show()
            }
        }
    }
}