package com.example.controledetreino

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CadastroExercicioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro_exercicio)

        val txtTitulo = findViewById<TextView>(R.id.txtTituloTreino)
        val inputNome = findViewById<EditText>(R.id.inputNomeExercicio)
        val inputSeries = findViewById<EditText>(R.id.inputSeriesRepeticoes)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarExercicio)
        val btnVoltar = findViewById<Button>(R.id.btnVoltarCadastro)

        val nomeTreino = intent.getStringExtra("treino")
        val exercicioAtual = intent.getStringExtra("exercicioAtual")
        val posicao = intent.getIntExtra("posicao", -1)

        btnVoltar.setOnClickListener {
            finish()
        }

        if (posicao != -1 && exercicioAtual != null) {
            val partes = exercicioAtual.split(" - ")
            if (partes.size == 2) {
                inputNome.setText(partes[0])
                inputSeries.setText(partes[1])
            } else {
                inputNome.setText(exercicioAtual)
            }
            btnSalvar.text = "Atualizar Exercício"
        }

        btnSalvar.setOnClickListener {
            val nome = inputNome.text.toString()
            val series = inputSeries.text.toString()

            if (nome.isNotEmpty() && series.isNotEmpty()) {
                val novoExercicio = "$nome - $series"

                if (posicao != -1) {
                    Dados.listaExercicios[nomeTreino]?.set(posicao, novoExercicio)
                    Toast.makeText(this, "Exercício atualizado!", Toast.LENGTH_SHORT).show()
                } else {
                    Dados.listaExercicios[nomeTreino]?.add(novoExercicio)
                    Toast.makeText(this, "Exercício criado!", Toast.LENGTH_SHORT).show()
                }

                finish()
            } else {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}