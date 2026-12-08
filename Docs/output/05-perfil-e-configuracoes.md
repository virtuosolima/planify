# Plano 05 — Área de Usuário, Configurações e Preferências

## 1. Contexto
O aplicativo Planify atualmente depende exclusivamente das configurações do sistema operacional para definir o tema (claro/escuro) e não possui uma área centralizada para o usuário gerenciar suas informações e preferências de uso.

## 2. Objetivo
Criar uma área de perfil acessível pela tela inicial que permita ao usuário personalizar sua experiência, alternar o tema manualmente e visualizar informações da conta, garantindo que essas preferências sejam persistidas.

## 3. Diagnóstico Atual
*   **HomeScreen.kt:** A `TopAppBar` possui apenas o título "Planify". Não há botões de ação no canto superior direito.
*   **Navegação:** O `NavTarget.kt` e `NavGraph.kt` não possuem rotas para uma tela de perfil ou configurações.
*   **Persistência:** O app usa Room para dados de negócio, mas não possui `DataStore` ou `SharedPreferences` para preferências de UI.

## 4. Arquivos Envolvidos
*   `src/src/main/java/br/edu/ifpe/planify/navigation/NavTarget.kt`
*   `src/src/main/java/br/edu/ifpe/planify/navigation/NavGraph.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/home/HomeScreen.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/perfil/PerfilScreen.kt` (Novo)
*   `src/src/main/java/br/edu/ifpe/planify/data/local/PreferencesManager.kt` (Novo)
*   `src/src/main/java/br/edu/ifpe/planify/ui/theme/Theme.kt`

## 5. Passo a Passo

### 5.1 Persistência de Preferências
1.  Adicionar a dependência do `androidx.datastore:datastore-preferences` no `build.gradle.kts`.
2.  Criar `PreferencesManager.kt` para salvar e ler a preferência de tema (Auto, Light, Dark).
3.  Integrar o `PreferencesManager` no `PlanifyApplication` ou via Hilt/Factory para os ViewModels.

### 5.2 Interface da Área de Perfil
1.  Adicionar `Perfil` ao `NavTarget.kt` e configurar a rota no `NavGraph.kt`.
2.  Na `HomeScreen.kt`, adicionar um `IconButton` com `Icons.Default.AccountCircle` nas `actions` da `TopAppBar`.
3.  Criar `PerfilScreen.kt` com:
    *   Cabeçalho com foto (placeholder) e nome do usuário.
    *   Seção de "Configurações de Aparência" com um `Switch` ou `Dropdown` para o tema.
    *   Seção "Sobre" com a versão do app.

### 5.3 Integração com o Tema
1.  Modificar o `PlanifyTheme` em `Theme.kt` para aceitar um estado de tema vindo do DataStore, além do `isSystemInDarkTheme()`.
2.  Garantir que a mudança de tema seja refletida instantaneamente em todas as telas.

## 6. Orientações para o Gemini
*   "Implemente um PreferencesManager usando Jetpack DataStore para salvar a escolha de tema do usuário."
*   "Adicione um ícone de perfil no canto superior direito da HomeScreen que navegue para uma nova tela de Perfil."
*   "Crie uma tela de Perfil que permita ao usuário alternar manualmente entre modo claro e escuro."

## 7. Cuidados Técnicos
*   **Recomposição:** A alteração do tema no DataStore deve disparar uma recomposição global. Use `collectAsState` no nível mais alto do app (`MainActivity`).
*   **Simplicidade:** Evitar adicionar configurações que o app ainda não suporta (ex: notificações push remotas).

## 8. Critérios de Aceite
- [ ] Ícone de perfil visível na Home.
- [ ] Tela de perfil acessível e funcional.
- [ ] O usuário consegue forçar o modo escuro mesmo com o sistema em modo claro.
- [ ] A escolha do usuário é mantida após fechar e abrir o app.

## 9. Testes
1.  Clicar no ícone de perfil na Home.
2.  Alterar o tema para "Escuro" e voltar para a Home.
3.  Fechar o aplicativo completamente (kill process) e abrir novamente para verificar se o tema permanece escuro.

## 10. Git
*   **Branch:** `feature/perfil-e-preferencias`
*   **Commit:** `feat: adicionar tela de perfil e persistencia de tema com DataStore`
