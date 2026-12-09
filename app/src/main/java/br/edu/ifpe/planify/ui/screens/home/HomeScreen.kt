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
import br.edu.ifpe.planify.model.AppointmentStatus
import br.edu.ifpe.planify.model.Compromisso
import br.edu.ifpe.planify.model.Notificacao
import br.edu.ifpe.planify.model.PaymentStatus
import br.edu.ifpe.planify.ui.components.SummaryCard
import br.edu.ifpe.planify.ui.theme.PrimaryBlue
import br.edu.ifpe.planify.ui.theme.TextSecondary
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
    
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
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
                Row {
                    TextButton(
                        onClick = {
                            appointmentToAction?.let { compromissoViewModel.delete(it) }
                            appointmentToAction = null
                        }
                    ) { Text("Excluir Permanentemente") }
                    TextButton(onClick = { appointmentToAction = null }) { Text("Voltar") }
                }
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
        snackbarHost = { SnackbarHost(snackbarHostState) },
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
            NavigationBar(containerColor = Color.White) {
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
                .background(Color(0xFFF8F9FA))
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

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Compromissos do dia",
                modifier = Modifier.padding(horizontal = 16.dp),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.weight(1f)) {
                when (val state = uiState) {
                    is HomeUiState.Carregando -> HomeLoadingContent()
                    is HomeUiState.Vazio -> HomeEmptyContent()
                    is HomeUiState.Sucesso -> {
                        AppointmentsList(
                            compromissos = state.compromissos,
                            onAction = { appointment -> appointmentToAction = appointment }
                        )
                    }
                    is HomeUiState.Erro -> HomeErrorContent(
                        mensagem = state.mensagem,
                        onRetry = { compromissoViewModel.recarregar() }
                    )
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
        Row(modifier = Modifier.fillMaxWidth()) {
            SummaryCard(title = "Atendimentos", value = totalCompromissos.toString(), modifier = Modifier.weight(1f))
            SummaryCard(title = "Clientes Ativos", value = totalClientes.toString(), modifier = Modifier.weight(1f))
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
                    containerColor = if (isSelected) PrimaryBlue else Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.width(60.dp)
            ) {
                Column(
                    modifier = Modifier.padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale("pt", "BR")),
                        color = if (isSelected) Color.White else TextSecondary,
                        fontSize = 12.sp
                    )
                    Text(
                        text = date.dayOfMonth.toString(),
                        color = if (isSelected) Color.White else PrimaryBlue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppointmentsList(compromissos: List<Compromisso>, onAction: (Compromisso) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items = compromissos, key = { it.id }) { appointment ->
            val dismissState = rememberSwipeToDismissBoxState(
                confirmValueChange = { value ->
                    if (value == SwipeToDismissBoxValue.EndToStart) {
                        onAction(appointment)
                        false
                    } else { false }
                }
            )
            SwipeToDismissBox(
                state = dismissState,
                enableDismissFromStartToEnd = false,
                backgroundContent = {
                    val color = when (dismissState.dismissDirection) {
                        SwipeToDismissBoxValue.EndToStart -> MaterialTheme.colorScheme.secondary
                        else -> Color.Transparent
                    }
                    Box(modifier = Modifier.fillMaxSize().background(color, RoundedCornerShape(16.dp)).padding(horizontal = 20.dp), contentAlignment = Alignment.CenterEnd) {
                        Icon(Icons.Default.Settings, contentDescription = "Gerenciar", tint = Color.White)
                    }
                }
            ) {
                AppointmentItem(appointment)
            }
        }
    }
}

@Composable
fun AppointmentItem(appointment: Compromisso) {
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
    val isCanceled = appointment.status == AppointmentStatus.CANCELADO
    
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().alpha(if (isCanceled) 0.6f else 1f)
    ) {
        Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = appointment.horarioInicial.format(timeFormatter),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isCanceled) Color.Gray else PrimaryBlue
                )
                if (appointment.temLembrete && !isCanceled) {
                    Icon(Icons.Default.Notifications, contentDescription = null, tint = PrimaryBlue, modifier = Modifier.size(16.dp))
                }
            }
            Spacer(modifier = Modifier.width(20.dp))
            Box(modifier = Modifier.width(1.dp).height(40.dp).background(Color.LightGray))
            Spacer(modifier = Modifier.width(20.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = appointment.descricao, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                Text(text = "Valor: R$ %.2f".format(appointment.valor), style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            }
            Surface(
                color = if (isCanceled) Color.LightGray else if (appointment.statusPagamento == PaymentStatus.PAGO) Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = if (isCanceled) "CANCELADO" else appointment.statusPagamento.name,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isCanceled) Color.DarkGray else if (appointment.statusPagamento == PaymentStatus.PAGO) Color(0xFF2E7D32) else Color(0xFFE65100)
                )
            }
        }
    }
}

@Composable
fun HomeLoadingContent() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(color = PrimaryBlue)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Sincronizando agenda...", color = TextSecondary)
        }
    }
}

@Composable
fun HomeEmptyContent() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            Icon(
                imageVector = Icons.Default.DateRange,
                contentDescription = null,
                modifier = Modifier.size(64.dp),
                tint = PrimaryBlue.copy(alpha = 0.2f)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Tudo tranquilo por aqui!",
                style = MaterialTheme.typography.headlineSmall,
                color = PrimaryBlue,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Você não tem nenhum compromisso agendado para este dia.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun HomeErrorContent(mensagem: String, onRetry: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.error
            )
            Text(
                text = "Ops! Ocorreu um problema",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = mensagem,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium
            )
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Text("Tentar Novamente", color = Color.White)
            }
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
    Column(modifier = Modifier.padding(16.dp).heightIn(max = 500.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Central de Notificações", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            if (notifications.any { !it.lida }) {
                TextButton(onClick = onMarkAllAsRead) { Text("Limpar Tudo") }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        if (notifications.isEmpty()) {
            Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                Text("Nenhuma notificação", color = TextSecondary)
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(notifications) { notification ->
                    NotificationItem(notification, onMarkAsRead, onDelete)
                }
            }
        }
    }
}

@Composable
fun NotificationItem(notification: Notificacao, onMarkAsRead: (Notificacao) -> Unit, onDelete: (Notificacao) -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = if (notification.lida) Color.Transparent else PrimaryBlue.copy(alpha = 0.05f)),
        modifier = Modifier.fillMaxWidth().clickable { if (!notification.lida) onMarkAsRead(notification) }
    ) {
        ListItem(
            headlineContent = { Text(notification.titulo, fontWeight = if (notification.lida) FontWeight.Normal else FontWeight.Bold) },
            supportingContent = { Text(notification.mensagem) },
            trailingContent = { IconButton(onClick = { onDelete(notification) }) { Icon(Icons.Default.Delete, contentDescription = null) } },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent)
        )
    }
}
