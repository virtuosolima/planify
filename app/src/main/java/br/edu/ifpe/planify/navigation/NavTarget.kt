package br.edu.ifpe.planify.navigation

sealed class NavTarget(val route: String) {
    object Login : NavTarget("login")
    object Home : NavTarget("home")
    object Clientes : NavTarget("clientes")
    object AddCliente : NavTarget("add_cliente")
    object EditarCliente : NavTarget("editar_cliente/{clienteId}") {
        fun createRoute(id: Int) = "editar_cliente/$id"
    }
    object Servicos : NavTarget("servicos")
    object AddServico : NavTarget("add_servico")
    object EditarServico : NavTarget("editar_servico/{servicoId}") {
        fun createRoute(id: Int) = "editar_servico/$id"
    }
    object NovoCompromisso : NavTarget("novo_compromisso")
    object Perfil : NavTarget("perfil")
    object Dashboard : NavTarget("dashboard")
}
