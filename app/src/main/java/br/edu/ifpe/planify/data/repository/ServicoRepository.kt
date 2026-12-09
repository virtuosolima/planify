package br.edu.ifpe.planify.data.repository

import br.edu.ifpe.planify.data.local.dao.ServicoDao
import br.edu.ifpe.planify.model.Servico
import kotlinx.coroutines.flow.Flow

class ServicoRepository(
    private val servicoDao: ServicoDao,
    private val authRepository: AuthRepository
) {
    private fun getUserId() = authRepository.getUserId() ?: ""

    fun getAllServicos(usuarioId: String): Flow<List<Servico>> = 
        servicoDao.getAllServicos(usuarioId)

    suspend fun getServicoById(id: Int, usuarioId: String): Servico? = 
        servicoDao.getServicoById(id, usuarioId)

    suspend fun insert(servico: Servico) = 
        servicoDao.insertServico(servico.copy(usuarioId = getUserId()))

    suspend fun update(servico: Servico) = servicoDao.updateServico(servico)

    suspend fun delete(servico: Servico) = servicoDao.deleteServico(servico)
}
