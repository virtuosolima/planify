package br.edu.ifpe.planify.ui.screens.compromisso

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import br.edu.ifpe.planify.ui.components.PlanifyButton
import br.edu.ifpe.planify.ui.components.PlanifyTextField
import br.edu.ifpe.planify.ui.theme.PrimaryBlue
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import br.edu.ifpe.planify.model.Cliente
import br.edu.ifpe.planify.model.Compromisso
import br.edu.ifpe.planify.model.PaymentStatus
import br.edu.ifpe.planify.model.Servico
import br.edu.ifpe.planify.ui.viewmodel.ClienteViewModel
import br.edu.ifpe.planify.ui.viewmodel.CompromissoViewModel
import br.edu.ifpe.planify.ui.viewmodel.ServicoViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompromissoFormScreen(
    compromissoViewModel: CompromissoViewModel,
    clienteViewModel: ClienteViewModel,
    servicoViewModel: ServicoViewModel,
    onNavigateBack: () -> Unit,
    onSave: () -> Unit
) {
    val allClientes by clienteViewModel.allClientes.collectAsState()
    val servicos by servicoViewModel.allServicos.collectAsState()

    // PLANO 03: Filtrar apenas clientes ativos para novos agendamentos
    val activeClientes = remember(allClientes) { allClientes.filter { it.ativo } }

    var selectedCliente by remember { mutableStateOf<Cliente?>(null) }
    var selectedServico by remember { mutableStateOf<Servico?>(null) }
    
    var selectedDate by remember { mutableStateOf<LocalDate?>(null) }
    var selectedTime by remember { mutableStateOf<LocalTime?>(null) }
    var valor by remember { mutableStateOf("") }
    var lembreteAtivo by remember { mutableStateOf(false) }

    var expandedCliente by remember { mutableStateOf(false) }
    var expandedServico by remember { mutableStateOf(false) }
    
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    // PLANO 02: Formatação amigável
    val friendlyDateFormatter = DateTimeFormatter.ofPattern("dd 'de' MMM, yyyy", Locale("pt", "BR"))
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    val datePickerState = rememberDatePickerState(
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                val day = Instant.ofEpochMilli(utcTimeMillis).atZone(ZoneOffset.UTC).toLocalDate()
                return !day.isBefore(LocalDate.now())
            }
        }
    )
    
    val timePickerState = rememberTimePickerState(
        initialHour = LocalTime.now().hour,
        initialMinute = LocalTime.now().minute
    )

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        selectedDate = Instant.ofEpochMilli(millis)
                            .atZone(ZoneOffset.UTC)
                            .toLocalDate()
                    }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancelar") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePicker) {
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    selectedTime = LocalTime.of(timePickerState.hour, timePickerState.minute)
                    showTimePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) { Text("Cancelar") }
            },
            text = {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    TimePicker(state = timePickerState)
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Novo Agendamento", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryBlue)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Seleção de Cliente
            ExposedDropdownMenuBox(
                expanded = expandedCliente,
                onExpandedChange = { expandedCliente = !expandedCliente }
            ) {
                PlanifyTextField(
                    value = selectedCliente?.nome ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = "Selecionar Cliente",
                    placeholder = "Escolha um cliente",
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    modifier = Modifier.menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = expandedCliente,
                    onDismissRequest = { expandedCliente = false }
                ) {
                    activeClientes.forEach { cliente ->
                        DropdownMenuItem(
                            text = { Text(cliente.nome) },
                            onClick = {
                                selectedCliente = cliente
                                expandedCliente = false
                            }
                        )
                    }
                }
            }

            // Seleção de Serviço
            ExposedDropdownMenuBox(
                expanded = expandedServico,
                onExpandedChange = { expandedServico = !expandedServico }
            ) {
                PlanifyTextField(
                    value = selectedServico?.nome ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = "Selecionar Serviço",
                    placeholder = "Escolha um serviço",
                    leadingIcon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
                    modifier = Modifier.menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = expandedServico,
                    onDismissRequest = { expandedServico = false }
                ) {
                    servicos.forEach { servico ->
                        DropdownMenuItem(
                            text = { Text(servico.nome) },
                            onClick = {
                                selectedServico = servico
                                valor = servico.preco.toString()
                                expandedServico = false
                            }
                        )
                    }
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(modifier = Modifier.weight(1f).clickable { showDatePicker = true }) {
                    PlanifyTextField(
                        value = selectedDate?.format(friendlyDateFormatter) ?: "",
                        onValueChange = {},
                        label = "Data",
                        readOnly = true,
                        enabled = false,
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = "Selecione",
                        trailingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                        colors = OutlinedTextFieldDefaults.colors(
                            disabledTextColor = MaterialTheme.colorScheme.onSurface,
                            disabledBorderColor = MaterialTheme.colorScheme.outline,
                            disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            disabledTrailingIconColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
                Box(modifier = Modifier.weight(1f).clickable { showTimePicker = true }) {
                    PlanifyTextField(
                        value = selectedTime?.format(timeFormatter) ?: "",
                        onValueChange = {},
                        label = "Horário",
                        readOnly = true,
                        enabled = false,
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = "Selecione",
                        trailingIcon = { Icon(Icons.Default.Notifications, contentDescription = null) },
                        colors = OutlinedTextFieldDefaults.colors(
                            disabledTextColor = MaterialTheme.colorScheme.onSurface,
                            disabledBorderColor = MaterialTheme.colorScheme.outline,
                            disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            disabledTrailingIconColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }

            PlanifyTextField(
                value = valor,
                onValueChange = { valor = it },
                label = "Valor do Atendimento (R$)",
                placeholder = "0,00",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Ativar Lembrete", 
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Notificar antes do atendimento", 
                        color = MaterialTheme.colorScheme.onSurfaceVariant, 
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Switch(
                    checked = lembreteAtivo,
                    onCheckedChange = { lembreteAtivo = it }
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            PlanifyButton(
                text = "Confirmar Agendamento",
                enabled = selectedCliente != null && selectedServico != null && selectedDate != null && selectedTime != null,
                onClick = {
                    val compromisso = Compromisso(
                        usuarioId = "", // ViewModel preencherá com o ID real
                        clienteId = selectedCliente?.id ?: 0,
                        servicoId = selectedServico?.id ?: 0,
                        descricao = "${selectedServico?.nome} - ${selectedCliente?.nome}",
                        data = selectedDate!!,
                        horarioInicial = selectedTime!!,
                        valor = valor.toDoubleOrNull() ?: 0.0,
                        statusPagamento = PaymentStatus.PENDENTE,
                        temLembrete = lembreteAtivo
                    )
                    
                    compromissoViewModel.insert(compromisso)
                    onSave()
                }
            )
        }
    }
}
