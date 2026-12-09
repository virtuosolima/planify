package br.edu.ifpe.planify

import android.app.Application
import br.edu.ifpe.planify.data.local.PlanifyDatabase
import br.edu.ifpe.planify.data.local.PreferencesManager
import br.edu.ifpe.planify.data.repository.*
import br.edu.ifpe.planify.notification.NotificationScheduler

class PlanifyApplication : Application() {
    val database by lazy { PlanifyDatabase.getDatabase(this) }
    
    val authRepository by lazy { AuthRepository() }
    
    val clienteRepository by lazy { ClienteRepository(database.clienteDao(), authRepository) }
    val servicoRepository by lazy { ServicoRepository(database.servicoDao(), authRepository) }
    val compromissoRepository by lazy { CompromissoRepository(database.compromissoDao(), authRepository) }
    val lembreteRepository by lazy { LembreteRepository(database.lembreteDao(), authRepository) }
    val notificacaoRepository by lazy { NotificacaoRepository(database.notificacaoDao(), authRepository) }
    
    val notificationScheduler by lazy { NotificationScheduler(this) }
    val preferencesManager by lazy { PreferencesManager(this) }
}
