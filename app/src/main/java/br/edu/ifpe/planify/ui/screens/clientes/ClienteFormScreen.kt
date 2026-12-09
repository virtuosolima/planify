package br.edu.ifpe.planify.ui.screens.clientes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import br.edu.ifpe.planify.model.Cliente
import br.edu.ifpe.planify.ui.viewmodel.ClienteViewModel
import br.edu.ifpe.planify.ui.components.PlanifyButton
import br.edu.ifpe.planify.ui.components.PlanifyTextField
import br.edu.ifpe.planify.ui.theme.PrimaryBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClienteFormScreen(
    viewModel: ClienteViewModel,
    clienteId: Int? = null,
    onNavigateBack: () -> Unit,
    onSave: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }
    var observacoes by remember { mutableStateOf("") }
    val isEditing = clienteId != null

    LaunchedEffect(clienteId) {
        if (isEditing) {
            // Lógica de busca no ViewModel
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Editar Cliente" else "Novo Cliente", color = Color.White, fontWeight = FontWeight.Bold) },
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
            PlanifyTextField(value = nome, onValueChange = { nome = it }, label = "Nome Completo")
            PlanifyTextField(value = telefone, onValueChange = { telefone = it }, label = "Telefone", keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
            PlanifyTextField(value = observacoes, onValueChange = { observacoes = it }, label = "Observações")
            Spacer(modifier = Modifier.weight(1f))
            PlanifyButton(
                text = "Salvar Cliente",
                enabled = nome.isNotBlank() && telefone.isNotBlank(),
                onClick = {
                    viewModel.insert(Cliente(nome = nome, telefone = telefone, observacoes = observacoes))
                    onSave()
                }
            )
        }
    }
}
