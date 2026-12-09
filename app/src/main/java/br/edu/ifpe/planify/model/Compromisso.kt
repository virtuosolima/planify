package br.edu.ifpe.planify.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.time.LocalTime

@Entity(tableName = "compromissos")
data class Compromisso(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val clienteId: Int,
    val servicoId: Int,
    val data: LocalDate,
    val horarioInicial: LocalTime,
    val horarioFinal: LocalTime,
    val descricao: String,
    val valor: Double,
    val temLembrete: Boolean = false,
    val status: AppointmentStatus = AppointmentStatus.ATIVO,
    val statusPagamento: PaymentStatus = PaymentStatus.PENDENTE,
    val usuarioId: String = ""
)
