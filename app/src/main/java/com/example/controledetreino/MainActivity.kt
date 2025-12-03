package com.example.controledetreino

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var adapter: TreinoAdapter
    lateinit var listaTreinosDados: MutableList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnCriarTreino = findViewById<Button>(R.id.btnCriarTreino)

        btnCriarTreino.setOnClickListener {
            val intent = Intent(this, CadastroTreinoActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        atualizarLista()
    }

    fun atualizarLista() {
        val listaTreinos = findViewById<ListView>(R.id.listaTreinos)

        listaTreinosDados = Dados.listaExercicios.keys.toMutableList()

        adapter = TreinoAdapter(this, listaTreinosDados,
            aoClicarTreino = { posicao ->
                val treinoSelecionado = listaTreinosDados[posicao]
                val intent = Intent(this, ExerciciosActivity::class.java)
                intent.putExtra("treino", treinoSelecionado)
                startActivity(intent)
            },
            aoClicarExcluir = { posicao ->
                val treinoParaRemover = listaTreinosDados[posicao]
                Dados.listaExercicios.remove(treinoParaRemover)
                atualizarLista()
                Toast.makeText(this, "Treino excluído!", Toast.LENGTH_SHORT).show()
            }
        )

        listaTreinos.adapter = adapter
    }
}