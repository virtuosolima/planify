# Plano de Evolução Planify - Diagnóstico Atual

## 1. Contexto
O Planify é um aplicativo de gestão para pequenos empreendedores desenvolvido em Jetpack Compose e Room. O aplicativo já possui as entidades core (`Cliente`, `Servico`, `Compromisso`, `Lembrete`) e fluxos básicos de navegação e persistência.

## 2. Diagnóstico Técnico por Camada

### 2.1 Interface (UI)
*   **Tema:** Implementado em `ui/theme/Theme.kt` usando Material 3. Existe suporte a `isSystemInDarkTheme()`, mas as definições de cores em `Color.kt` e a aplicação nos componentes em `HomeScreen.kt` e `CompromissoFormScreen.kt` parecem ignorar ou sobrescrever cores semânticas, causando problemas de contraste no modo escuro.
*   **Componentes:** Uso de componentes customizados como `PlanifyTextField` e `PlanifyButton` em `ui/components/` (assumido pela estrutura).
*   **Formulários:** O `CompromissoFormScreen.kt` utiliza `PlanifyTextField` para entrada manual de data (`DD/MM/AAAA`) e hora (`HH:mm`), o que gera erros de parsing e má experiência do usuário.

### 2.2 Dados (Data & Model)
*   **Room:** Banco de dados `PlanifyDatabase` versão 1, com DAOs para as 4 entidades.
*   **Modelos:** 
    *   `Compromisso`: Contém `data` (LocalDate), `horarioInicial` (LocalTime), `valor` (Double) e `statusPagamento`. Não possui campo de `status` para cancelamento.
    *   `Cliente`: Cadastro básico de nome e telefone. Não possui flag de `ativo/desativado`.
*   **Arquitetura:** Segue o padrão Repository e ViewModel, garantindo separação de preocupações.

### 2.3 Notificações
*   Existe um pacote `notification`, indicando infraestrutura inicial para lembretes, mas não há lógica para notificações de eventos de cancelamento ou central de notificações interna.

### 2.4 Autenticação e Preferências
*   O app atualmente é 100% local e offline.
*   Não existe gerenciamento de estado de tema (preferência do usuário) persistente; depende apenas do sistema.
*   Não há integração com Firebase ou Google Sign-In no `build.gradle.kts`.

## 3. Arquivos Principais Identificados
*   `src/src/main/java/br/edu/ifpe/planify/ui/theme/Theme.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/theme/Color.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/home/HomeScreen.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/compromisso/CompromissoFormScreen.kt`
*   `src/src/main/java/br/edu/ifpe/planify/model/Compromisso.kt`
*   `src/src/main/java/br/edu/ifpe/planify/model/Cliente.kt`
*   `src/src/main/java/br/edu/ifpe/planify/data/local/PlanifyDatabase.kt`

## 4. Riscos Iniciais
*   Alterações no Schema do Room (`Compromisso` e `Cliente`) exigirão migrações ou reinicialização do banco de dados.
*   Implementação de Google Login exigirá mudanças profundas na `MainActivity` e na lógica de inicialização do app.
