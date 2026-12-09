package br.edu.ifpe.planify.ui.viewmodel

import androidx.lifecycle.*
import br.edu.ifpe.planify.data.repository.AuthRepository
import br.edu.ifpe.planify.data.repository.ServicoRepository
import br.edu.ifpe.planify.model.Servico
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class ServicoViewModel(
    private val repository: ServicoRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val usuarioId: String get() = authRepository.getUserId() ?: ""

    val allServicos: StateFlow<List<Servico>> = authRepository.currentUser
        .flatMapLatest { user: FirebaseUser? ->
            if (user != null) {
                repository.getAllServicos(user.uid)
            } else {
                flowOf(emptyList())
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun insert(servico: Servico) = viewModelScope.launch {
        repository.insert(servico)
    }

    fun update(servico: Servico) = viewModelScope.launch {
        repository.update(servico)
    }

    fun delete(servico: Servico) = viewModelScope.launch {
        repository.delete(servico)
    }

    suspend fun getServicoById(id: Int): Servico? = repository.getServicoById(id, usuarioId)
}

class ServicoViewModelFactory(
    private val repository: ServicoRepository,
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ServicoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ServicoViewModel(repository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
