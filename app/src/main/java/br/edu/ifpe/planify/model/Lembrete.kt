package br.edu.ifpe.planify.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "lembretes")
data class Lembrete(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val compromissoId: Int,
    val dataLembrete: LocalDateTime,
    val mensagem: String,
    val disparado: Boolean = false,
    val usuarioId: String = ""
)
