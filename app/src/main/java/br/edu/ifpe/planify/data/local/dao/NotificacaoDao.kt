package br.edu.ifpe.planify.data.local.dao

import androidx.room.*
import br.edu.ifpe.planify.model.Notificacao
import kotlinx.coroutines.flow.Flow

@Dao
interface NotificacaoDao {
    @Query("SELECT * FROM notificacoes WHERE usuarioId = :usuarioId ORDER BY dataHora DESC")
    fun getAllNotificacoes(usuarioId: String): Flow<List<Notificacao>>

    @Query("SELECT COUNT(*) FROM notificacoes WHERE usuarioId = :usuarioId AND lida = 0")
    fun getUnreadCount(usuarioId: String): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotificacao(notificacao: Notificacao)

    @Update
    suspend fun updateNotificacao(notificacao: Notificacao)

    @Query("UPDATE notificacoes SET lida = 1 WHERE id = :id")
    suspend fun markAsRead(id: Int)

    @Query("UPDATE notificacoes SET lida = 1 WHERE usuarioId = :usuarioId")
    suspend fun markAllAsRead(usuarioId: String)

    @Delete
    suspend fun deleteNotificacao(notificacao: Notificacao)

    @Query("DELETE FROM notificacoes WHERE dataHora < :thresholdISO AND usuarioId = :usuarioId")
    suspend fun deleteOldNotifications(thresholdISO: String, usuarioId: String)
}
