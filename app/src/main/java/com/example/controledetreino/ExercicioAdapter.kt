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
    private val listaExercicios: List<Exercicio>, 
    private val aoClicarEditar: (Exercicio) -> Unit,
    private val aoClicarExcluir: (Exercicio) -> Unit
) : ArrayAdapter<Exercicio>(context, 0, listaExercicios) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_exercicio, parent, false)
        val exercicio = getItem(position)

        val txtNome = view.findViewById<TextView>(R.id.txtNomeExercicio)
        val btnEditar = view.findViewById<ImageView>(R.id.btnEditar)
        val btnExcluir = view.findViewById<ImageView>(R.id.btnExcluir)

        if (exercicio != null) {
            val textoFormatado = "${exercicio.nome} - ${exercicio.series} - ${exercicio.carga}"
            txtNome.text = textoFormatado

            btnEditar.setOnClickListener { aoClicarEditar(exercicio) }
            btnExcluir.setOnClickListener { aoClicarExcluir(exercicio) }
        }

        return view
    }
}