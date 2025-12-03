package com.example.controledetreino

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class TreinoAdapter(
    context: Context,
    private val listaTreinos: MutableList<String>,
    private val aoClicarTreino: (Int) -> Unit,
    private val aoClicarExcluir: (Int) -> Unit
) : ArrayAdapter<String>(context, 0, listaTreinos) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_treino, parent, false)

        val treino = listaTreinos[position]

        val txtNome = view.findViewById<TextView>(R.id.txtNomeTreino)
        val btnExcluir = view.findViewById<ImageView>(R.id.btnExcluirTreino)

        txtNome.text = treino

        view.setOnClickListener {
            aoClicarTreino(position)
        }
        btnExcluir.setOnClickListener {
            aoClicarExcluir(position)
        }

        return view
    }
}