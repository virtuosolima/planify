package br.edu.ifpe.planify.data.local.dao

import androidx.room.*
import br.edu.ifpe.planify.model.Compromisso
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

data class FaturamentoPorDia(
    val data: LocalDate,
    val total: Double
)

data class ServicoPopularidade(
    val nome: String,
    val quantidade: Int
)

@Dao
interface CompromissoDao {
    @Query("SELECT * FROM compromissos WHERE usuarioId = :usuarioId ORDER BY data ASC, horarioInicial ASC")
    fun getAllCompromissos(usuarioId: String): Flow<List<Compromisso>>

    @Query("SELECT * FROM compromissos WHERE data = :date AND usuarioId = :usuarioId ORDER BY horarioInicial ASC")
    fun getCompromissosByDate(date: LocalDate, usuarioId: String): Flow<List<Compromisso>>

    @Query("SELECT * FROM compromissos WHERE id = :id AND usuarioId = :usuarioId")
    suspend fun getCompromissoById(id: Int, usuarioId: String): Compromisso?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompromisso(compromisso: Compromisso): Long

    @Update
    suspend fun updateCompromisso(compromisso: Compromisso)

    @Delete
    suspend fun deleteCompromisso(compromisso: Compromisso)

    // Consultas para o Dashboard
    @Query("""
        SELECT data, SUM(valor) as total 
        FROM compromissos 
        WHERE usuarioId = :usuarioId AND status = 'ATIVO' 
        AND data BETWEEN :inicio AND :fim
        GROUP BY data 
        ORDER BY data ASC
    """)
    fun getFaturamentoPeriodo(usuarioId: String, inicio: LocalDate, fim: LocalDate): Flow<List<FaturamentoPorDia>>

    @Query("""
        SELECT s.nome as nome, COUNT(c.id) as quantidade 
        FROM servicos s
        JOIN compromissos c ON s.id = c.servicoId
        WHERE c.usuarioId = :usuarioId AND c.status = 'ATIVO' 
        GROUP BY s.id
        ORDER BY quantidade DESC 
        LIMIT :limit
    """)
    fun getServicosMaisPopulares(usuarioId: String, limit: Int): Flow<List<ServicoPopularidade>>
}
