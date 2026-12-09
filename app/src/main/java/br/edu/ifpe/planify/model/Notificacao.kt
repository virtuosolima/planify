package br.edu.ifpe.planify.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "notificacoes")
data class Notificacao(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val usuarioId: String,
    val titulo: String,
    val mensagem: String,
    val dataHora: LocalDateTime = LocalDateTime.now(),
    val lida: Boolean = false,
    val compromissoId: Int? = null
)
