package br.edu.ifpe.planify.data.local.dao

import androidx.room.*
import br.edu.ifpe.planify.model.Lembrete
import kotlinx.coroutines.flow.Flow

@Dao
interface LembreteDao {
    @Query("SELECT * FROM lembretes WHERE usuarioId = :usuarioId ORDER BY dataLembrete ASC")
    fun getLembretesByUser(usuarioId: String): Flow<List<Lembrete>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLembrete(lembrete: Lembrete)

    @Update
    suspend fun updateLembrete(lembrete: Lembrete)

    @Delete
    suspend fun deleteLembrete(lembrete: Lembrete)
    
    @Query("SELECT * FROM lembretes WHERE disparado = 0 AND dataLembrete <= datetime('now', 'localtime')")
    suspend fun getLembretesPendentes(): List<Lembrete>
}
