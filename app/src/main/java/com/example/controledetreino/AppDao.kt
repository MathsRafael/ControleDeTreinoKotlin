package com.example.controledetreino

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface AppDao {
    @Query("SELECT * FROM treinos")
    suspend fun getTodosTreinos(): List<Treino>

    @Insert
    suspend fun inserirTreino(treino: Treino)

    @Delete
    suspend fun deletarTreino(treino: Treino)

    @Query("SELECT * FROM exercicios WHERE treinoId = :treinoId")
    suspend fun getExerciciosDoTreino(treinoId: Int): List<Exercicio>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirExercicio(exercicio: Exercicio)

    @Delete
    suspend fun deletarExercicio(exercicio: Exercicio)

    @Update
    suspend fun atualizarExercicio(exercicio: Exercicio)
}