package com.example.controledetreino

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ExerciciosActivity : AppCompatActivity() {

    lateinit var adapter: ExercicioAdapter
    lateinit var listaExerciciosDados: MutableList<String>
    var nomeTreino: String? = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercicios)

        val txtTituloTreino = findViewById<TextView>(R.id.txtTituloTreino)
        val btnNovoExercicio = findViewById<Button>(R.id.btnNovoExercicio)
        val btnVoltar = findViewById<Button>(R.id.btnVoltarExercicio)

        nomeTreino = intent.getStringExtra("treino")
        txtTituloTreino.text = nomeTreino

        btnNovoExercicio.setOnClickListener {
            val intent = Intent(this, CadastroExercicioActivity::class.java)
            intent.putExtra("treino", nomeTreino)
            startActivity(intent)
        }

        btnVoltar.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        atualizarLista()
    }

    fun atualizarLista() {
        val listaExercicios = findViewById<ListView>(R.id.listaExercicios)

        listaExerciciosDados = Dados.listaExercicios[nomeTreino] ?: mutableListOf()

        adapter = ExercicioAdapter(this, listaExerciciosDados,
            aoClicarEditar = { posicao ->
                val intent = Intent(this, CadastroExercicioActivity::class.java)
                intent.putExtra("treino", nomeTreino)
                intent.putExtra("posicao", posicao)
                intent.putExtra("exercicioAtual", listaExerciciosDados[posicao])
                startActivity(intent)
            },
            aoClicarExcluir = { posicao ->
                Dados.listaExercicios[nomeTreino]?.removeAt(posicao)
                atualizarLista()
                Toast.makeText(this, "Excluído com sucesso!", Toast.LENGTH_SHORT).show()
            }
        )

        listaExercicios.adapter = adapter
    }
}