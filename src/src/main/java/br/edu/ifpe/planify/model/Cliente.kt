package br.edu.ifpe.planify.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clientes")
data class Cliente(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val usuarioId: String = "",
    val nome: String,
    val telefone: String,
    val ativo: Boolean = true,
    val observacoes: String? = null
)