# Plano 03 — Cancelamento de Serviços e Clientes

## 1. Contexto
Atualmente, o aplicativo permite apenas a exclusão definitiva de compromissos e clientes através de gestos (swipe to delete). Isso causa perda de dados históricos e financeiros, além de não permitir que o usuário diferencie um serviço que foi "desmarcado" de um que nunca existiu.

## 2. Objetivo
Implementar um sistema de "cancelamento" (soft delete ou mudança de status) para compromissos e um estado de "inativo" para clientes, preservando a integridade dos dados e o histórico financeiro.

## 3. Diagnóstico Atual (Resolvido)
*   **Modelos:** 
    *   `Compromisso.kt`: Adicionado `AppointmentStatus` (ATIVO, CANCELADO).
    *   `Cliente.kt`: Adicionado campo `ativo: Boolean`.
*   **UI:** `HomeScreen.kt` agora exibe diálogo para Cancelar ou Excluir.
*   **Banco de Dados:** DAOs suportam atualização de status.

## 4. Arquivos Envolvidos
*   `src/src/main/java/br/edu/ifpe/planify/model/Compromisso.kt`
*   `src/src/main/java/br/edu/ifpe/planify/model/Cliente.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/home/HomeScreen.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/clientes/ClienteListScreen.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/servicos/ServicoListScreen.kt`

## 8. Critérios de Aceite
- [x] Possibilidade de cancelar um compromisso sem removê-lo da tela/banco.
- [x] Confirmação visual clara (tag CANCELADO) para itens cancelados.
- [x] O faturamento mensal reflete apenas serviços não cancelados.
- [x] Diálogo de confirmação impedindo exclusões acidentais.
- [x] Suporte a Modo Escuro e contraste corrigido na tela de Serviços.

## 9. Testes Realizados
1.  Swipe em compromisso -> Cancelar: Card permanece com tag vermelha, faturamento diminui.
2.  Listagem de Clientes: Clientes inativos aparecem ao final com tag "INATIVO".
3.  Seleção de Clientes: Apenas clientes ativos aparecem no formulário de novo agendamento.
4.  Modo Escuro: Todas as telas (Home, Clientes, Serviços) respeitam o tema do sistema.
