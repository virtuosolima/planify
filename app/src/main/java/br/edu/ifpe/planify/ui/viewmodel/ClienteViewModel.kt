package br.edu.ifpe.planify.ui.viewmodel

import androidx.lifecycle.*
import br.edu.ifpe.planify.data.repository.AuthRepository
import br.edu.ifpe.planify.data.repository.ClienteRepository
import br.edu.ifpe.planify.model.Cliente
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class ClienteViewModel(
    private val repository: ClienteRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val usuarioId: String get() = authRepository.getUserId() ?: ""

    val allClientes: StateFlow<List<Cliente>> = authRepository.currentUser
        .flatMapLatest { user ->
            repository.getAllClientes(user?.uid ?: "")
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun insert(cliente: Cliente) = viewModelScope.launch {
        repository.insert(cliente.copy(usuarioId = usuarioId))
    }

    fun update(cliente: Cliente) = viewModelScope.launch {
        repository.update(cliente)
    }
    
    fun alternarAtivacaoCliente(cliente: Cliente) = viewModelScope.launch {
        repository.update(cliente.copy(ativo = !cliente.ativo))
    }

    fun delete(cliente: Cliente) = viewModelScope.launch {
        repository.delete(cliente)
    }

    suspend fun getClienteById(id: Int): Cliente? = repository.getClienteById(id, usuarioId)

    // Integração com Retrofit
    fun fetchClientesRemotos(onResult: (Result<List<Cliente>>) -> Unit = {}) = viewModelScope.launch {
        val result = repository.fetchClientesRemotos()
        onResult(result)
    }

    fun enviarClienteRemoto(cliente: Cliente, onResult: (Result<Cliente?>) -> Unit = {}) = viewModelScope.launch {
        val result = repository.syncClienteRemoto(cliente)
        onResult(result)
    }
}

class ClienteViewModelFactory(
    private val repository: ClienteRepository,
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ClienteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ClienteViewModel(repository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
