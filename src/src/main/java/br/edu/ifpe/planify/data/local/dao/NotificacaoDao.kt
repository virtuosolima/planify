package br.edu.ifpe.planify.data.local.dao

import androidx.room.*
import br.edu.ifpe.planify.model.Notificacao
import kotlinx.coroutines.flow.Flow

@Dao
interface NotificacaoDao {
    @Query("SELECT * FROM notificacoes WHERE usuarioId = :usuarioId ORDER BY dataHora DESC")
    fun getAllNotificacoes(usuarioId: String): Flow<List<Notificacao>>

    @Query("SELECT COUNT(*) FROM notificacoes WHERE lida = 0 AND usuarioId = :usuarioId")
    fun getUnreadCount(usuarioId: String): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(notificacao: Notificacao)

    @Query("UPDATE notificacoes SET lida = 1 WHERE id = :id AND usuarioId = :usuarioId")
    suspend fun markAsRead(id: Int, usuarioId: String)

    @Query("UPDATE notificacoes SET lida = 1 WHERE usuarioId = :usuarioId")
    suspend fun markAllAsRead(usuarioId: String)

    @Delete
    suspend fun delete(notificacao: Notificacao)

    @Query("DELETE FROM notificacoes WHERE dataHora < :thresholdISO AND usuarioId = :usuarioId")
    suspend fun deleteOldNotifications(thresholdISO: String, usuarioId: String)
}
