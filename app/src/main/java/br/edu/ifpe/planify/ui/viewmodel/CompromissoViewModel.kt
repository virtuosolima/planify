package br.edu.ifpe.planify.ui.viewmodel

import androidx.lifecycle.*
import br.edu.ifpe.planify.data.repository.AuthRepository
import br.edu.ifpe.planify.data.repository.CompromissoRepository
import br.edu.ifpe.planify.data.repository.NotificacaoRepository
import br.edu.ifpe.planify.model.AppointmentStatus
import br.edu.ifpe.planify.model.Compromisso
import br.edu.ifpe.planify.model.Notificacao
import br.edu.ifpe.planify.notification.NotificationScheduler
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalCoroutinesApi::class)
class CompromissoViewModel(
    private val repository: CompromissoRepository,
    private val notificacaoRepository: NotificacaoRepository,
    private val authRepository: AuthRepository,
    private val notificationScheduler: NotificationScheduler
) : ViewModel() {

    private val _selectedDate = MutableStateFlow(LocalDate.now())
    val selectedDate: StateFlow<LocalDate> = _selectedDate

    // Combina o usuário logado com a data selecionada para uma lista reativa
    val compromissosForDate: StateFlow<List<Compromisso>> = combine(
        authRepository.currentUser,
        _selectedDate
    ) { user, date ->
        user?.uid to date
    }.flatMapLatest { (uid, date) ->
        if (uid != null) repository.getCompromissosByDate(date, uid)
        else flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allCompromissos: StateFlow<List<Compromisso>> = authRepository.currentUser
        .flatMapLatest { user ->
            if (user != null) repository.getAllCompromissos(user.uid)
            else flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Carregando)
    val uiState: StateFlow<HomeUiState> = _uiState

    private var observarJob: Job? = null

    init { observar() }

    private fun observar() {
        observarJob?.cancel()
        observarJob = viewModelScope.launch {
            _uiState.value = HomeUiState.Carregando
            combine(authRepository.currentUser, _selectedDate) { user, date -> user?.uid to date }
                .flatMapLatest { (uid, date) ->
                    if (uid != null) repository.getCompromissosByDate(date, uid) else flowOf(emptyList())
                }
                .catch {
                    _uiState.value = HomeUiState.Erro("Não foi possível carregar os compromissos. Tente novamente.")
                }
                .collect { lista ->
                    _uiState.value = if (lista.isEmpty()) HomeUiState.Vazio else HomeUiState.Sucesso(lista)
                }
        }
    }

    private val currentUserId: String get() = authRepository.getUserId() ?: ""

    fun selectDate(date: LocalDate) {
        _selectedDate.value = date
    }

    fun insert(compromisso: Compromisso) = viewModelScope.launch {
        val userCompromisso = compromisso.copy(usuarioId = currentUserId)
        val id = repository.insert(userCompromisso)
        if (userCompromisso.temLembrete) {
            notificationScheduler.scheduleNotification(userCompromisso.copy(id = id.toInt()))
        }
    }

    fun update(compromisso: Compromisso) = viewModelScope.launch {
        repository.update(compromisso)
        if (compromisso.temLembrete && compromisso.status == AppointmentStatus.ATIVO) {
            notificationScheduler.scheduleNotification(compromisso)
        } else {
            notificationScheduler.cancelNotification(compromisso.id)
        }
    }

    fun cancelarCompromisso(compromisso: Compromisso) = viewModelScope.launch {
        val compromissoCancelado = compromisso.copy(status = AppointmentStatus.CANCELADO)
        repository.update(compromissoCancelado)
        notificationScheduler.cancelNotification(compromisso.id)

        // Notificação do Android (Sistema)
        notificationScheduler.showImmediateNotification(
            title = "Compromisso Cancelado",
            message = "O serviço '${compromisso.descricao}' foi registrado como cancelado.",
            notificationId = compromisso.id
        )

        // Notificação Interna (Banco de Dados)
        val dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

        notificacaoRepository.insert(
            Notificacao(
                usuarioId = currentUserId,
                titulo = "Compromisso Cancelado",
                mensagem = "O serviço '${compromisso.descricao}' agendado para ${compromisso.data.format(dateFormatter)} às ${compromisso.horarioInicial.format(timeFormatter)} foi cancelado.",
                compromissoId = compromisso.id
            )
        )
    }

    fun delete(compromisso: Compromisso) = viewModelScope.launch {
        repository.delete(compromisso)
        notificationScheduler.cancelNotification(compromisso.id)
    }

    fun recarregar() = observar()
}

class CompromissoViewModelFactory(
    private val repository: CompromissoRepository,
    private val notificacaoRepository: NotificacaoRepository,
    private val authRepository: AuthRepository,
    private val notificationScheduler: NotificationScheduler
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CompromissoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CompromissoViewModel(repository, notificacaoRepository, authRepository, notificationScheduler) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
