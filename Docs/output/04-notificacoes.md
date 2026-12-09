# Plano 04 — Notificações de Cancelamento e Central de Avisos

## 1. Contexto (Concluído)
Sistema de notificações implementado. O profissional agora recebe confirmações visuais de cancelamentos e lembretes automáticos de agenda.

## 2. Objetivo
Implementar um sistema de notificações internas (log) e disparos locais (Android System) para manter o profissional ciente de sua agenda.

## 3. Diagnóstico Atual (Resolvido)
*   **Log de Eventos:** Entidade `Notificacao` criada e integrada ao fluxo de cancelamento.
*   **UI:** Ícone de sino com badge e ModalBottomSheet implementados na Home.
*   **Lembretes:** `NotificationScheduler` integrado ao `AlarmManager`.

## 8. Critérios de Aceite
- [x] O banco de dados registra um novo item ao cancelar um serviço.
- [x] O ícone de notificações na Home reflete o status de "não lidas".
- [x] A tela de notificações exibe os detalhes corretos do cancelamento.
- [x] É possível marcar notificações como lidas ou excluí-las.
- [x] Lembretes são programados 30 min antes do atendimento.
- [x] Limpeza automática de notificações com mais de 30 dias.

## 9. Testes Realizados
1.  **Cancelamento:** Ao cancelar um compromisso, a notificação aparece instantaneamente na central.
2.  **Badge:** O contador no ícone de sino atualiza em tempo real conforme as mensagens são lidas.
3.  **Sistema:** Notificações de alta prioridade configuradas para Android 8.0+.
