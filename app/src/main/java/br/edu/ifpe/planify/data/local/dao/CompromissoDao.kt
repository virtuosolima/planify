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
    val servicoId: Int,
    val nome: String,
    val quantidade: Int
)

@Dao
interface CompromissoDao {
    @Query("SELECT * FROM compromissos WHERE usuarioId = :usuarioId ORDER BY data DESC")
    fun getAllCompromissos(usuarioId: String): Flow<List<Compromisso>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompromisso(compromisso: Compromisso): Long

    @Delete
    suspend fun deleteCompromisso(compromisso: Compromisso)

    @Query("""
        SELECT date(data) as data, SUM(valor) as total 
        FROM compromissos 
        WHERE usuarioId = :usuarioId AND data BETWEEN :inicio AND :fim
        GROUP BY date(data)
    """)
    fun getFaturamentoPeriodo(usuarioId: String, inicio: LocalDate, fim: LocalDate): Flow<List<FaturamentoPorDia>>

    @Query("""
        SELECT c.servicoId, s.nome, COUNT(c.id) as quantidade
        FROM compromissos c
        JOIN servicos s ON c.servicoId = s.id
        WHERE c.usuarioId = :usuarioId
        GROUP BY c.servicoId
        ORDER BY quantidade DESC
        LIMIT :limit
    """)
    fun getServicosMaisPopulares(usuarioId: String, limit: Int): Flow<List<ServicoPopularidade>>
}
