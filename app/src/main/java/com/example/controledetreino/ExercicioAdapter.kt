package com.example.controledetreino

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class ExercicioAdapter(
    context: Context,
    private val listaExercicios: MutableList<String>,
    private val aoClicarEditar: (Int) -> Unit,
    private val aoClicarExcluir: (Int) -> Unit
) : ArrayAdapter<String>(context, 0, listaExercicios) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_exercicio, parent, false)

        val exercicio = listaExercicios[position]

        val txtNome = view.findViewById<TextView>(R.id.txtNomeExercicio)
        val btnEditar = view.findViewById<ImageView>(R.id.btnEditar)
        val btnExcluir = view.findViewById<ImageView>(R.id.btnExcluir)

        txtNome.text = exercicio

        btnEditar.setOnClickListener {
            aoClicarEditar(position)
        }

        btnExcluir.setOnClickListener {
            aoClicarExcluir(position)
        }

        return view
    }
}