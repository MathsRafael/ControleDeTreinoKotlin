package com.example.controledetreino

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class ExerciciosActivity : AppCompatActivity() {

    private lateinit var adapter: ExercicioAdapter
    private val db by lazy { AppDatabase.getDatabase(this) }

    private var treinoId: Int = -1
    private var treinoNome: String? = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercicios)

        val txtTitulo = findViewById<TextView>(R.id.txtTituloTreino)
        val btnNovo = findViewById<Button>(R.id.btnNovoExercicio)
        val btnVoltar = findViewById<Button>(R.id.btnVoltarExercicio)

        treinoId = intent.getIntExtra("treinoId", -1)
        treinoNome = intent.getStringExtra("treinoNome")

        txtTitulo.text = treinoNome

        btnNovo.setOnClickListener {
            val intent = Intent(this, CadastroExercicioActivity::class.java)
            intent.putExtra("treinoId", treinoId)
            startActivity(intent)
        }

        btnVoltar.setOnClickListener { finish() }
    }

    override fun onResume() {
        super.onResume()
        if (treinoId != -1) atualizarLista()
    }

    private fun atualizarLista() {
        val listaView = findViewById<ListView>(R.id.listaExercicios)

        lifecycleScope.launch {
            val listaExercicios = db.appDao().getExerciciosDoTreino(treinoId)

            adapter = ExercicioAdapter(this@ExerciciosActivity, listaExercicios,
                aoClicarEditar = { exercicio ->
                    val intent = Intent(this@ExerciciosActivity, CadastroExercicioActivity::class.java)
                    intent.putExtra("treinoId", treinoId)
                    intent.putExtra("exercicioId", exercicio.id)
                    intent.putExtra("nome", exercicio.nome)
                    intent.putExtra("series", exercicio.series)
                    intent.putExtra("carga", exercicio.carga)
                    startActivity(intent)
                },
                aoClicarExcluir = { exercicio ->
                    lifecycleScope.launch {
                        db.appDao().deletarExercicio(exercicio)
                        atualizarLista()
                        Toast.makeText(this@ExerciciosActivity, "Excluído!", Toast.LENGTH_SHORT).show()
                    }
                }
            )
            listaView.adapter = adapter
        }
    }
}