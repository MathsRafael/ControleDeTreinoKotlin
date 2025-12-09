package com.example.controledetreino

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: TreinoAdapter
    private val db by lazy { AppDatabase.getDatabase(this) }
    private val userPreferences by lazy { UserPreferences(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnCriarTreino = findViewById<Button>(R.id.btnCriarTreino)
        val txtTitulo = findViewById<TextView>(R.id.txtTituloMain)

        txtTitulo.setOnClickListener {
            mostrarDialogoEditarNome()
        }

        lifecycleScope.launch {
            userPreferences.getUserName.collect { nome ->
                txtTitulo.text = "Treinos de $nome"
            }
        }

        btnCriarTreino.setOnClickListener {
            val intent = Intent(this, CadastroTreinoActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        atualizarLista()
    }

    private fun atualizarLista() {
        val listaTreinosView = findViewById<ListView>(R.id.listaTreinos)

        lifecycleScope.launch {
            val listaTreinos = db.appDao().getTodosTreinos()

            adapter = TreinoAdapter(this@MainActivity, listaTreinos,
                aoClicarTreino = { treino ->
                    val intent = Intent(this@MainActivity, ExerciciosActivity::class.java)
                    intent.putExtra("treinoId", treino.id)
                    intent.putExtra("treinoNome", treino.nome)
                    startActivity(intent)
                },
                aoClicarExcluir = { treino ->
                    lifecycleScope.launch {
                        db.appDao().deletarTreino(treino)
                        atualizarLista()
                        Toast.makeText(this@MainActivity, "Treino excluído!", Toast.LENGTH_SHORT).show()
                    }
                }
            )
            listaTreinosView.adapter = adapter
        }
    }
    private fun mostrarDialogoEditarNome() {
        val input = android.widget.EditText(this)
        AlertDialog.Builder(this)
            .setTitle("Configurar Nome")
            .setView(input)
            .setPositiveButton("Salvar") { _, _ ->
                val novoNome = input.text.toString()
                lifecycleScope.launch {
                    userPreferences.saveUserName(novoNome)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}