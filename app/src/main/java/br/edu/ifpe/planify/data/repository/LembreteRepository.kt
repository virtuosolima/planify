package br.edu.ifpe.planify.data.repository

import br.edu.ifpe.planify.data.local.dao.LembreteDao
import br.edu.ifpe.planify.model.Lembrete
import kotlinx.coroutines.flow.Flow

class LembreteRepository(private val lembreteDao: LembreteDao) {
    fun getAllLembretes(usuarioId: String): Flow<List<Lembrete>> = lembreteDao.getAllLembretes(usuarioId)

    fun getLembretesForCompromisso(compromissoId: Int, usuarioId: String): Flow<List<Lembrete>> = 
        lembreteDao.getLembretesForCompromisso(compromissoId, usuarioId)

    suspend fun insert(lembrete: Lembrete) = lembreteDao.insertLembrete(lembrete)

    suspend fun update(lembrete: Lembrete) = lembreteDao.updateLembrete(lembrete)

    suspend fun delete(lembrete: Lembrete) = lembreteDao.deleteLembrete(lembrete)
}
