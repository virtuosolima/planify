package br.edu.ifpe.planify.ui.viewmodel

import androidx.lifecycle.*
import br.edu.ifpe.planify.data.repository.AuthRepository
import br.edu.ifpe.planify.data.repository.CompromissoRepository
import br.edu.ifpe.planify.model.AppointmentStatus
import br.edu.ifpe.planify.model.Compromisso
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate

@OptIn(ExperimentalCoroutinesApi::class)
class CompromissoViewModel(
    private val repository: CompromissoRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _selectedDate = MutableStateFlow(LocalDate.now())
    val selectedDate: StateFlow<LocalDate> = _selectedDate

    val allCompromissos: StateFlow<List<Compromisso>> = authRepository.currentUser
        .flatMapLatest { user: FirebaseUser? ->
            if (user != null) {
                repository.getAllCompromissos(user.uid)
            } else {
                flowOf(emptyList())
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val uiState: StateFlow<HomeUiState> = combine(allCompromissos, _selectedDate) { compromissos, date ->
        val filtered = compromissos.filter { it.data == date }
        if (filtered.isEmpty()) HomeUiState.Vazio else HomeUiState.Sucesso(filtered)
    }.catch { e ->
        emit(HomeUiState.Erro(e.message ?: "Erro ao carregar compromissos"))
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeUiState.Carregando)

    fun selectDate(date: LocalDate) {
        _selectedDate.value = date
    }

    fun recarregar() {
        // A atualização é reativa
    }

    fun carregarCompromissos() {
        // Compatibilidade com a UI
    }

    fun insert(compromisso: Compromisso) = viewModelScope.launch {
        repository.insertCompromisso(compromisso)
    }

    fun cancelarCompromisso(compromisso: Compromisso) = viewModelScope.launch {
        repository.insertCompromisso(compromisso.copy(status = AppointmentStatus.CANCELADO))
    }

    fun delete(compromisso: Compromisso) = viewModelScope.launch {
        repository.deleteCompromisso(compromisso)
    }
}
