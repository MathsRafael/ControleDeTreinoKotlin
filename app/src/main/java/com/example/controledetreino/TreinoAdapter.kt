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
    private val listaTreinos: List<Treino>,
    private val aoClicarTreino: (Treino) -> Unit,
    private val aoClicarExcluir: (Treino) -> Unit
) : ArrayAdapter<Treino>(context, 0, listaTreinos) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_treino, parent, false)
        val treino = getItem(position)

        val txtNome = view.findViewById<TextView>(R.id.txtNomeTreino)
        val btnExcluir = view.findViewById<ImageView>(R.id.btnExcluirTreino)

        if (treino != null) {
            txtNome.text = treino.nome

            view.setOnClickListener { aoClicarTreino(treino) }
            btnExcluir.setOnClickListener { aoClicarExcluir(treino) }
        }

        return view
    }
}