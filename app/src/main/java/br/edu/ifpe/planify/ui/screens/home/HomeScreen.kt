package br.edu.ifpe.planify.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifpe.planify.R
import br.edu.ifpe.planify.ui.components.SummaryCard
import br.edu.ifpe.planify.ui.theme.PrimaryBlue
import br.edu.ifpe.planify.model.Compromisso
import br.edu.ifpe.planify.model.AppointmentStatus
import br.edu.ifpe.planify.model.PaymentStatus
import br.edu.ifpe.planify.model.Notificacao
import br.edu.ifpe.planify.ui.viewmodel.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    compromissoViewModel: CompromissoViewModel,
    clienteViewModel: ClienteViewModel,
    servicoViewModel: ServicoViewModel,
    notificacaoViewModel: NotificacaoViewModel,
    onNavigateToNovoCompromisso: () -> Unit,
    onNavigateToClientes: () -> Unit,
    onNavigateToServicos: () -> Unit,
    onNavigateToPerfil: () -> Unit,
    onNavigateToDashboard: () -> Unit
) {
    val allCompromissos by compromissoViewModel.allCompromissos.collectAsState()
    val allClientes by clienteViewModel.allClientes.collectAsState()
    val selectedDate by compromissoViewModel.selectedDate.collectAsState()
    val uiState by compromissoViewModel.uiState.collectAsState()
    
    val notifications by notificacaoViewModel.allNotificacoes.collectAsState()
    val unreadCount by notificacaoViewModel.unreadCount.collectAsState()
    
    val sheetState = rememberModalBottomSheetState()
    var showNotificationSheet by remember { mutableStateOf(false) }
    var appointmentToAction by remember { mutableStateOf<Compromisso?>(null) }

    if (appointmentToAction != null) {
        AlertDialog(
            onDismissRequest = { appointmentToAction = null },
            title = { Text("Gerenciar Compromisso") },
            text = { Text("O que você deseja fazer com este agendamento?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        appointmentToAction?.let { compromissoViewModel.cancelarCompromisso(it) }
                        appointmentToAction = null
                    }
                ) { Text("Cancelar Agendamento", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { appointmentToAction = null }) { Text("Voltar") }
            }
        )
    }

    if (showNotificationSheet) {
        ModalBottomSheet(
            onDismissRequest = { showNotificationSheet = false },
            sheetState = sheetState
        ) {
            NotificationSheetContent(
                notifications = notifications,
                onMarkAsRead = { notificacaoViewModel.markAsRead(it.id) },
                onMarkAllAsRead = { notificacaoViewModel.markAllAsRead() },
                onDelete = { notificacaoViewModel.delete(it) }
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Planify", color = Color.White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryBlue),
                actions = {
                    BadgedBox(
                        badge = { if (unreadCount > 0) Badge { Text(unreadCount.toString()) } }
                    ) {
                        IconButton(onClick = { showNotificationSheet = true }) {
                            Icon(Icons.Default.Notifications, contentDescription = "Notificações", tint = Color.White)
                        }
                    }
                    IconButton(onClick = onNavigateToPerfil) {
                        Icon(Icons.Default.AccountCircle, contentDescription = "Perfil", tint = Color.White)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToNovoCompromisso,
                containerColor = PrimaryBlue,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Novo Compromisso")
            }
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToClientes,
                    icon = { Icon(Icons.Default.Person, contentDescription = "Clientes") },
                    label = { Text("Clientes") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToServicos,
                    icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Serviços") },
                    label = { Text("Serviços") }
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            val now = LocalDate.now()
            val activeCompromissosMonth = allCompromissos.filter { 
                it.status == AppointmentStatus.ATIVO && it.data.month == now.month 
            }
            val canceledCompromissosMonth = allCompromissos.filter { 
                it.status == AppointmentStatus.CANCELADO && it.data.month == now.month 
            }

            Box(modifier = Modifier.clickable { onNavigateToDashboard() }) {
                SummarySection(
                    totalCompromissos = activeCompromissosMonth.size,
                    totalClientes = allClientes.filter { it.ativo }.size,
                    valorTotal = activeCompromissosMonth.sumOf { it.valor },
                    valorCancelado = canceledCompromissosMonth.sumOf { it.valor }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            DatePickerSection(
                selectedDate = selectedDate,
                onDateSelected = { compromissoViewModel.selectDate(it) }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.weight(1f)) {
                when (val state = uiState) {
                    is HomeUiState.Carregando -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    is HomeUiState.Vazio -> Text("Nenhum compromisso hoje", modifier = Modifier.align(Alignment.Center))
                    is HomeUiState.Sucesso -> {
                        AppointmentsList(
                            compromissos = state.compromissos,
                            onAction = { appointment -> appointmentToAction = appointment }
                        )
                    }
                    else -> {}
                }
            }
        }
    }
}

@Composable
fun SummarySection(totalCompromissos: Int, totalClientes: Int, valorTotal: Double, valorCancelado: Double) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(PrimaryBlue)
            .padding(16.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            SummaryCard(title = "Faturamento", value = "R$ %.2f".format(valorTotal), modifier = Modifier.weight(1f))
            SummaryCard(title = "Cancelados", value = "R$ %.2f".format(valorCancelado), modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun DatePickerSection(selectedDate: LocalDate, onDateSelected: (LocalDate) -> Unit) {
    val days = (-2..12).map { LocalDate.now().plusDays(it.toLong()) }
    LazyRow(
        modifier = Modifier.padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(days) { date ->
            val isSelected = date == selectedDate
            Card(
                onClick = { onDateSelected(date) },
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) PrimaryBlue else MaterialTheme.colorScheme.surface
                ),
                modifier = Modifier.width(60.dp)
            ) {
                Column(
                    modifier = Modifier.padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = date.dayOfMonth.toString(), color = if (isSelected) Color.White else PrimaryBlue)
                }
            }
        }
    }
}

@Composable
fun AppointmentsList(compromissos: List<Compromisso>, onAction: (Compromisso) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(compromissos) { appointment ->
            ListItem(
                headlineContent = { Text(appointment.descricao) },
                supportingContent = { Text("Valor: R$ %.2f".format(appointment.valor)) },
                trailingContent = { IconButton(onClick = { onAction(appointment) }) { Icon(Icons.Default.Delete, contentDescription = null) } }
            )
        }
    }
}

@Composable
fun NotificationSheetContent(
    notifications: List<Notificacao>,
    onMarkAsRead: (Notificacao) -> Unit,
    onMarkAllAsRead: () -> Unit,
    onDelete: (Notificacao) -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Notificações", style = MaterialTheme.typography.titleLarge)
        LazyColumn {
            items(notifications) { notification ->
                ListItem(
                    headlineContent = { Text(notification.titulo) },
                    supportingContent = { Text(notification.mensagem) },
                    trailingContent = { IconButton(onClick = { onDelete(notification) }) { Icon(Icons.Default.Close, contentDescription = null) } }
                )
            }
        }
    }
}
