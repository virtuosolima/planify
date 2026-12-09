package br.edu.ifpe.planify.data.repository

import br.edu.ifpe.planify.data.local.dao.ClienteDao
import br.edu.ifpe.planify.data.remote.PlanifyApiService
import br.edu.ifpe.planify.data.remote.RetrofitInstance
import br.edu.ifpe.planify.model.Cliente
import kotlinx.coroutines.flow.Flow

class ClienteRepository(
    private val clienteDao: ClienteDao,
    private val authRepository: AuthRepository,
    private val apiService: PlanifyApiService = RetrofitInstance.apiService
) {
    private fun getUserId() = authRepository.getUserId() ?: ""

    fun getAllClientes(usuarioId: String): Flow<List<Cliente>> = clienteDao.getAllClientes(usuarioId)

    suspend fun getClienteById(id: Int, usuarioId: String): Cliente? = clienteDao.getClienteById(id, usuarioId)

    suspend fun insertCliente(cliente: Cliente) = 
        clienteDao.insertCliente(cliente.copy(usuarioId = getUserId()))

    suspend fun updateCliente(cliente: Cliente) = clienteDao.updateCliente(cliente)

    suspend fun deleteCliente(cliente: Cliente) = clienteDao.deleteCliente(cliente)

    suspend fun fetchClientesRemotos(): Result<List<Cliente>> = try {
        val remotos = apiService.getClientes()
        Result.success(remotos)
    } catch (e: Exception) {
        Result.failure(e)
    }
}
