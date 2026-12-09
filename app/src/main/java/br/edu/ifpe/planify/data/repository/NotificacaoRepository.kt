package br.edu.ifpe.planify.data.repository

import br.edu.ifpe.planify.data.local.dao.NotificacaoDao
import br.edu.ifpe.planify.model.Notificacao
import kotlinx.coroutines.flow.Flow

class NotificacaoRepository(
    private val notificacaoDao: NotificacaoDao,
    private val authRepository: AuthRepository
) {
    private fun getUserId() = authRepository.getUserId() ?: ""

    fun getAllNotificacoes(usuarioId: String): Flow<List<Notificacao>> = 
        notificacaoDao.getAllNotificacoes(usuarioId)
    
    fun getUnreadCount(usuarioId: String): Flow<Int> = 
        notificacaoDao.getUnreadCount(usuarioId)

    suspend fun insert(notificacao: Notificacao) = 
        notificacaoDao.insertNotificacao(notificacao.copy(usuarioId = getUserId()))

    suspend fun markAsRead(id: Int) = notificacaoDao.markAsRead(id)

    suspend fun markAllAsRead() = notificacaoDao.markAllAsRead(getUserId())

    suspend fun delete(notificacao: Notificacao) = notificacaoDao.deleteNotificacao(notificacao)

    suspend fun deleteOldNotifications(thresholdISO: String) = 
        notificacaoDao.deleteOldNotifications(thresholdISO)
}
