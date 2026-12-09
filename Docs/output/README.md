# Plano de Melhorias e Evolução — Planify

Este diretório contém o planejamento detalhado para a evolução do aplicativo **Planify**, focado em resolver problemas de usabilidade, expandir funcionalidades e profissionalizar a arquitetura do sistema.

## 📋 Índice de Planos

| Arquivo | Etapa | Objetivo Principal |
| :--- | :--- | :--- |
| [00-diagnostico.md](00-diagnostico.md) | **Diagnóstico** | Análise técnica da situação atual do projeto e riscos. |
| [01-modo-escuro.md](01-modo-escuro.md) | **Etapa 1** | Correção de contraste e legibilidade no tema Dark. |
| [02-formularios-data-horario.md](02-formularios-data-horario.md) | **Etapa 2** | Implementação de DatePicker e TimePicker nativos. |
| [03-cancelamento.md](03-cancelamento.md) | **Etapa 3** | Gestão de status (Ativo/Cancelado) para serviços e clientes. |
| [04-notificacoes.md](04-notificacoes.md) | **Etapa 4** | Sistema de log de notificações para eventos de cancelamento. |
| [05-perfil-e-configuracoes.md](05-perfil-e-configuracoes.md) | **Etapa 5** | Área do usuário com persistência de preferências de tema. |
| [06-login-google.md](06-login-google.md) | **Etapa 6** | Autenticação Google e arquitetura multi-usuário no Room. |

## 🚀 Ordem Recomendada de Execução

Recomenda-se seguir a ordem numérica dos planos, pois existem dependências técnicas entre eles:

1.  **Fundação Visual (Etapa 1):** Essencial para a usabilidade básica em qualquer ambiente.
2.  **Qualidade de Dados (Etapa 2):** Garante que as novas funcionalidades das etapas seguintes recebam dados válidos.
3.  **Gestão de Status (Etapas 3 e 4):** A etapa 4 depende diretamente da mudança de modelagem realizada na etapa 3.
4.  **Recursos Avançados (Etapas 5 e 6):** O login com Google (Etapa 6) utiliza a estrutura de perfil criada na Etapa 5.

## ⚠️ Diretrizes Gerais de Implementação

*   **Padrão de Git:** Use a branch sugerida em cada arquivo e siga o padrão *Conventional Commits*.
*   **Arquitetura:** Mantenha a separação entre UI (Compose), ViewModel e Repository.
*   **Estabilidade:** Não realize migrações de banco de dados sem backup ou sem definir valores padrão para campos novos.
*   **Escopo:** Não adicione funcionalidades extras não descritas nos planos.

---
*Documentação gerada como parte do planejamento estratégico de evolução do Planify.*
