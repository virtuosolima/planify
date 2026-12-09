package br.edu.ifpe.planify.ui.viewmodel

import androidx.lifecycle.*
import br.edu.ifpe.planify.data.repository.AuthRepository
import br.edu.ifpe.planify.data.repository.NotificacaoRepository
import br.edu.ifpe.planify.model.Notificacao
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalCoroutinesApi::class)
class NotificacaoViewModel(
    private val repository: NotificacaoRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val usuarioId: String get() = authRepository.getUserId() ?: ""

    val allNotificacoes: StateFlow<List<Notificacao>> = authRepository.currentUser
        .flatMapLatest { user: FirebaseUser? ->
            if (user != null) {
                repository.getAllNotificacoes(user.uid)
            } else {
                flowOf(emptyList())
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val unreadCount: StateFlow<Int> = authRepository.currentUser
        .flatMapLatest { user: FirebaseUser? ->
            if (user != null) {
                repository.getUnreadCount(user.uid)
            } else {
                flowOf(0)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    init {
        limparNotificacoesAntigas()
    }

    fun markAsRead(id: Int) = viewModelScope.launch {
        if (usuarioId.isNotBlank()) {
            repository.markAsRead(id, usuarioId)
        }
    }

    fun markAllAsRead() = viewModelScope.launch {
        if (usuarioId.isNotBlank()) {
            repository.markAllAsRead(usuarioId)
        }
    }

    fun delete(notificacao: Notificacao) = viewModelScope.launch {
        repository.delete(notificacao)
    }
    
    fun limparNotificacoesAntigas() = viewModelScope.launch {
        if (usuarioId.isNotBlank()) {
            val threshold = LocalDateTime.now().minusDays(30)
            val thresholdISO = threshold.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            repository.deleteOldNotifications(thresholdISO, usuarioId)
        }
    }
}

class NotificacaoViewModelFactory(
    private val repository: NotificacaoRepository,
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotificacaoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NotificacaoViewModel(repository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
