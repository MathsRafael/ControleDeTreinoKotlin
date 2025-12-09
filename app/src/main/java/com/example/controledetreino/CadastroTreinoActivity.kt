package com.example.controledetreino

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class CadastroTreinoActivity : AppCompatActivity() {

    private val db by lazy { AppDatabase.getDatabase(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro_treino)

        val inputNome = findViewById<EditText>(R.id.inputNomeTreino)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarTreino)
        val btnVoltar = findViewById<Button>(R.id.btnVoltarTreino)

        btnVoltar.setOnClickListener { finish() }

        btnSalvar.setOnClickListener {
            val nome = inputNome.text.toString()

            if (nome.isNotEmpty()) {
                lifecycleScope.launch {
                    val novoTreino = Treino(nome = nome)
                    db.appDao().inserirTreino(novoTreino)
                    Toast.makeText(this@CadastroTreinoActivity, "Treino criado!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            } else {
                Toast.makeText(this, "Digite um nome", Toast.LENGTH_SHORT).show()
            }
        }
    }
}