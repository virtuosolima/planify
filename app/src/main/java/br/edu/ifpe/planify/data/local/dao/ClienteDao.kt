package br.edu.ifpe.planify.data.local.dao

import androidx.room.*
import br.edu.ifpe.planify.model.Cliente
import kotlinx.coroutines.flow.Flow

@Dao
interface ClienteDao {
    @Query("SELECT * FROM clientes WHERE usuarioId = :usuarioId ORDER BY nome ASC")
    fun getAllClientes(usuarioId: String): Flow<List<Cliente>>

    @Query("SELECT * FROM clientes WHERE id = :id AND usuarioId = :usuarioId")
    suspend fun getClienteById(id: Int, usuarioId: String): Cliente?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCliente(cliente: Cliente)

    @Update
    suspend fun updateCliente(cliente: Cliente)

    @Delete
    suspend fun deleteCliente(cliente: Cliente)
}
