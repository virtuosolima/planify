package br.edu.ifpe.planify.data.repository

import br.edu.ifpe.planify.data.local.dao.CompromissoDao
import br.edu.ifpe.planify.data.local.dao.FaturamentoPorDia
import br.edu.ifpe.planify.data.local.dao.ServicoPopularidade
import br.edu.ifpe.planify.model.Compromisso
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class CompromissoRepository(
    private val compromissoDao: CompromissoDao,
    private val authRepository: AuthRepository
) {
    private fun getUserId() = authRepository.getUserId() ?: ""

    fun getAllCompromissos(usuarioId: String): Flow<List<Compromisso>> = 
        compromissoDao.getAllCompromissos(usuarioId)

    fun getFaturamentoPeriodo(usuarioId: String, inicio: LocalDate, fim: LocalDate): Flow<List<FaturamentoPorDia>> =
        compromissoDao.getFaturamentoPeriodo(usuarioId, inicio, fim)

    fun getServicosMaisPopulares(usuarioId: String, limit: Int): Flow<List<ServicoPopularidade>> =
        compromissoDao.getServicosMaisPopulares(usuarioId, limit)

    suspend fun insertCompromisso(compromisso: Compromisso): Long = 
        compromissoDao.insertCompromisso(compromisso.copy(usuarioId = getUserId()))

    suspend fun deleteCompromisso(compromisso: Compromisso) = 
        compromissoDao.deleteCompromisso(compromisso)
}
