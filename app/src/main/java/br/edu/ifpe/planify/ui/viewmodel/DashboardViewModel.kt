package br.edu.ifpe.planify.ui.viewmodel

import androidx.lifecycle.*
import br.edu.ifpe.planify.data.repository.AuthRepository
import br.edu.ifpe.planify.data.repository.CompromissoRepository
import br.edu.ifpe.planify.data.local.dao.FaturamentoPorDia
import br.edu.ifpe.planify.data.local.dao.ServicoPopularidade
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import java.time.LocalDate

data class DashboardUiState(
    val faturamentoSemanal: List<FaturamentoPorDia> = emptyList(),
    val topServicos: List<ServicoPopularidade> = emptyList(),
    val totalPeriodo: Double = 0.0,
    val isLoading: Boolean = true
)

@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModel(
    private val compromissoRepository: CompromissoRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = authRepository.currentUser
        .flatMapLatest { user: FirebaseUser? ->
            if (user == null) {
                flowOf(DashboardUiState(isLoading = false))
            } else {
                val hoje = LocalDate.now()
                val inicioSemana = hoje.minusDays(6)
                
                combine(
                    compromissoRepository.getFaturamentoPeriodo(user.uid, inicioSemana, hoje),
                    compromissoRepository.getServicosMaisPopulares(user.uid, 5)
                ) { faturamento, populares ->
                    DashboardUiState(
                        faturamentoSemanal = faturamento,
                        topServicos = populares,
                        totalPeriodo = faturamento.sumOf { it.total },
                        isLoading = false
                    )
                }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DashboardUiState()
        )
}

class DashboardViewModelFactory(
    private val compromissoRepository: CompromissoRepository,
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DashboardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DashboardViewModel(compromissoRepository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
