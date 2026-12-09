package br.edu.ifpe.planify.data.repository

import br.edu.ifpe.planify.data.local.dao.LembreteDao
import br.edu.ifpe.planify.model.Lembrete
import kotlinx.coroutines.flow.Flow

class LembreteRepository(
    private val lembreteDao: LembreteDao,
    private val authRepository: AuthRepository
) {
    private fun getUserId() = authRepository.getUserId() ?: ""

    fun getAllLembretes(usuarioId: String): Flow<List<Lembrete>> = 
        lembreteDao.getLembretesByUser(usuarioId)

    suspend fun insert(lembrete: Lembrete) = 
        lembreteDao.insertLembrete(lembrete.copy(usuarioId = getUserId()))

    suspend fun update(lembrete: Lembrete) = lembreteDao.updateLembrete(lembrete)

    suspend fun delete(lembrete: Lembrete) = lembreteDao.deleteLembrete(lembrete)
    
    suspend fun getLembretesPendentes() = lembreteDao.getLembretesPendentes()
}
