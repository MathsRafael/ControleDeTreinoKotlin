package com.example.controledetreino

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class CadastroExercicioActivity : AppCompatActivity() {

    private val db by lazy { AppDatabase.getDatabase(this) }
    private var treinoId: Int = -1
    private var exercicioId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro_exercicio)

        val inputNome = findViewById<EditText>(R.id.inputNomeExercicio)
        val inputSeries = findViewById<EditText>(R.id.inputSeriesRepeticoes)
        val inputCarga = findViewById<EditText>(R.id.inputCarga)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarExercicio)
        val btnVoltar = findViewById<Button>(R.id.btnVoltarCadastro)

        treinoId = intent.getIntExtra("treinoId", -1)
        exercicioId = intent.getIntExtra("exercicioId", 0)

        if (exercicioId != 0) {
            inputNome.setText(intent.getStringExtra("nome"))
            inputSeries.setText(intent.getStringExtra("series"))
            inputCarga.setText(intent.getStringExtra("carga"))
            btnSalvar.text = "Atualizar"
        }

        btnVoltar.setOnClickListener { finish() }

        btnSalvar.setOnClickListener {
            val nome = inputNome.text.toString()
            val series = inputSeries.text.toString()
            val carga = inputCarga.text.toString()

            if (nome.isNotEmpty() && series.isNotEmpty() && treinoId != -1) {
                lifecycleScope.launch {
                    val exercicio = Exercicio(
                        id = exercicioId,
                        treinoId = treinoId,
                        nome = nome,
                        series = series,
                        carga = carga
                    )

                    if (exercicioId == 0) {
                        db.appDao().inserirExercicio(exercicio)
                    } else {
                        db.appDao().atualizarExercicio(exercicio)
                    }

                    Toast.makeText(this@CadastroExercicioActivity, "Salvo com sucesso!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            } else {
                Toast.makeText(this, "Preencha os dados corretamente", Toast.LENGTH_SHORT).show()
            }
        }
    }
}