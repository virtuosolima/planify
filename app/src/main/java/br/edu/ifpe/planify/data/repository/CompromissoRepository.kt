package br.edu.ifpe.planify.data.repository

import br.edu.ifpe.planify.data.local.dao.CompromissoDao
import br.edu.ifpe.planify.data.local.dao.FaturamentoPorDia
import br.edu.ifpe.planify.data.local.dao.ServicoPopularidade
import br.edu.ifpe.planify.model.Compromisso
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class CompromissoRepository(private val compromissoDao: CompromissoDao) {
    fun getAllCompromissos(usuarioId: String): Flow<List<Compromisso>> = compromissoDao.getAllCompromissos(usuarioId)

    fun getCompromissosByDate(date: LocalDate, usuarioId: String): Flow<List<Compromisso>> = 
        compromissoDao.getCompromissosByDate(date, usuarioId)

    suspend fun getCompromissoById(id: Int, usuarioId: String): Compromisso? = 
        compromissoDao.getCompromissoById(id, usuarioId)

    suspend fun insert(compromisso: Compromisso): Long = 
        compromissoDao.insertCompromisso(compromisso)

    suspend fun update(compromisso: Compromisso) = 
        compromissoDao.updateCompromisso(compromisso)

    suspend fun delete(compromisso: Compromisso) = 
        compromissoDao.deleteCompromisso(compromisso)

    fun getFaturamentoPeriodo(usuarioId: String, inicio: LocalDate, fim: LocalDate): Flow<List<FaturamentoPorDia>> =
        compromissoDao.getFaturamentoPeriodo(usuarioId, inicio, fim)

    fun getServicosMaisPopulares(usuarioId: String, limit: Int): Flow<List<ServicoPopularidade>> =
        compromissoDao.getServicosMaisPopulares(usuarioId, limit)
}
