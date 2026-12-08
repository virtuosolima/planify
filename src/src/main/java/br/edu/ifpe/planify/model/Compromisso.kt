package br.edu.ifpe.planify.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.time.LocalTime

// O QUE FAZ: Define a estrutura da tabela de compromissos.
// Responsável: Abner.
@Entity(tableName = "compromissos")
data class Compromisso(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val usuarioId: String,
    val clienteId: Int, 
    val servicoId: Int,
    val descricao: String,
    val data: LocalDate,
    val horarioInicial: LocalTime,
    val horarioFinal: LocalTime? = null,
    val valor: Double,
    val statusPagamento: PaymentStatus = PaymentStatus.PENDENTE,
    val status: AppointmentStatus = AppointmentStatus.ATIVO,
    val observacoes: String? = null,
    val temLembrete: Boolean = false
)
