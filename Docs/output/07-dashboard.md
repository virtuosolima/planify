# Plano 07 — Dashboard Analítico e Relatórios

## 1. Contexto
Com o aplicativo sendo utilizado diariamente, o volume de dados de compromissos cresce. Atualmente, o usuário vê apenas um resumo numérico na Home. Um Dashboard visual ajudará o profissional a entender quais serviços dão mais retorno e como está a saúde financeira do seu negócio ao longo do tempo.

## 2. Objetivo
Implementar uma tela de Dashboard com representações gráficas (mesmo que simplificadas com Compose) e estatísticas avançadas, filtradas pelo usuário logado.

## 3. Diagnóstico Atual
*   **Métricas:** Apenas soma total e média simples na Home.
*   **Navegação:** Não há link para uma visão detalhada de estatísticas.
*   **Consultas:** Os DAOs atuais retornam apenas listas simples, sem agrupamentos.

## 4. Arquivos Envolvidos
*   `src/src/main/java/br/edu/ifpe/planify/data/local/dao/CompromissoDao.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/dashboard/DashboardScreen.kt` (Novo)
*   `src/src/main/java/br/edu/ifpe/planify/navigation/NavTarget.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/home/HomeScreen.kt`

## 5. Passo a Passo

### 5.1 Evolução das Consultas (DAOs)
1.  Adicionar query para obter faturamento agrupado por data (últimos 7 ou 30 dias).
2.  Adicionar query para contar compromissos por `servicoId` para o ranking de popularidade.

### 5.2 Interface do Dashboard
1.  Criar `DashboardScreen.kt` com:
    *   **Cards de Destaque:** Faturamento Bruto vs. Líquido (se houver custos).
    *   **Gráfico de Barras:** Evolução semanal do faturamento (implementado com Canvas do Compose).
    *   **Lista de Top Serviços:** Os 3 serviços mais realizados.
2.  Integrar a navegação no `NavGraph.kt`.

### 5.3 Ponto de Entrada
1.  Na `HomeScreen.kt`, transformar o card de "Resumo" em um item clicável que leva ao Dashboard completo.

## 8. Critérios de Aceite
- [ ] Visualização clara do faturamento dos últimos 7 dias.
- [ ] Identificação dos serviços mais lucrativos.
- [ ] Filtro automático por `usuarioId` garantindo privacidade.
