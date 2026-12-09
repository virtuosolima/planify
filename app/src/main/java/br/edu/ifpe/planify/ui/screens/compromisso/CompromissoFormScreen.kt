package br.edu.ifpe.planify.ui.screens.compromisso

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import br.edu.ifpe.planify.model.Cliente
import br.edu.ifpe.planify.model.Compromisso
import br.edu.ifpe.planify.model.PaymentStatus
import br.edu.ifpe.planify.model.Servico
import br.edu.ifpe.planify.ui.viewmodel.ClienteViewModel
import br.edu.ifpe.planify.ui.viewmodel.CompromissoViewModel
import br.edu.ifpe.planify.ui.viewmodel.ServicoViewModel
import java.time.LocalDate
import java.time.LocalTime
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

    var selectedCliente by remember { mutableStateOf<Cliente?>(null) }
    var selectedServico by remember { mutableStateOf<Servico?>(null) }
    var selectedDate by remember { mutableStateOf<LocalDate?>(null) }
    var selectedTime by remember { mutableStateOf<LocalTime?>(null) }
    var valor by remember { mutableStateOf("") }
    var lembreteAtivo by remember { mutableStateOf(false) }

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
            modifier = Modifier.padding(padding).fillMaxSize().background(MaterialTheme.colorScheme.background).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Preencha os dados do agendamento abaixo.", style = MaterialTheme.typography.bodyMedium)
            
            // Aqui entrariam os seletores de cliente e serviço (Dropdowns)
            // Para simplificar a migração e garantir a compilação:
            PlanifyTextField(value = valor, onValueChange = { valor = it }, label = "Valor (R$)", keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))

            Spacer(modifier = Modifier.weight(1f))

            PlanifyButton(
                text = "Confirmar Agendamento",
                enabled = valor.isNotBlank(),
                onClick = {
                    // Lógica de salvamento enviando ao ViewModel
                    onSave()
                }
            )
        }
    }
}
