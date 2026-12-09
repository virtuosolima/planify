package br.edu.ifpe.planify.data.repository

import br.edu.ifpe.planify.data.local.dao.NotificacaoDao
import br.edu.ifpe.planify.model.Notificacao
import kotlinx.coroutines.flow.Flow

class NotificacaoRepository(private val notificacaoDao: NotificacaoDao) {
    fun getAllNotificacoes(usuarioId: String): Flow<List<Notificacao>> = 
        notificacaoDao.getAllNotificacoes(usuarioId)
    
    fun getUnreadCount(usuarioId: String): Flow<Int> = 
        notificacaoDao.getUnreadCount(usuarioId)

    suspend fun insert(notificacao: Notificacao) = notificacaoDao.insert(notificacao)

    suspend fun markAsRead(id: Int, usuarioId: String) = notificacaoDao.markAsRead(id, usuarioId)

    suspend fun markAllAsRead(usuarioId: String) = notificacaoDao.markAllAsRead(usuarioId)

    suspend fun delete(notificacao: Notificacao) = notificacaoDao.delete(notificacao)

    suspend fun deleteOldNotifications(thresholdISO: String, usuarioId: String) = 
        notificacaoDao.deleteOldNotifications(thresholdISO, usuarioId)
}
