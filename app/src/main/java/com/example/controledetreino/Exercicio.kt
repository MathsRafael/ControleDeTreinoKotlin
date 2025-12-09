package com.example.controledetreino

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "exercicios",
    foreignKeys = [
        ForeignKey(
            entity = Treino::class,
            parentColumns = ["id"],
            childColumns = ["treinoId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Exercicio(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val treinoId: Int,
    val nome: String,
    val series: String,
    val carga: String
)