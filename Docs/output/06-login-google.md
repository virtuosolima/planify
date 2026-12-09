# Plano 06 — Sistema de Autenticação e Login com Google

## 1. Contexto
O Planify foi concebido como um aplicativo de uso local e offline. Para permitir uma experiência personalizada e preparar o app para futura sincronização ou multi-dispositivo, é necessário implementar um sistema de autenticação utilizando o Google Sign-In.

## 2. Objetivo
Implementar uma barreira de autenticação (Login Screen) que garanta que o usuário esteja identificado antes de acessar seus dados, permitindo a entrada simplificada com a conta Google e a persistência da sessão.

## 3. Diagnóstico Atual
*   **Fluxo de Início:** A `MainActivity` inicia diretamente o `NavGraph` com `NavTarget.Home` como destino inicial.
*   **Dados:** As tabelas do Room (`Cliente`, `Compromisso`, etc.) não possuem um campo `usuarioId`. Os dados são globais no dispositivo.
*   **Dependências:** O `build.gradle.kts` não possui o SDK do Firebase ou Google Play Services Auth.

## 4. Arquivos Envolvidos
*   `src/build.gradle.kts`
*   `src/src/main/java/br/edu/ifpe/planify/navigation/NavTarget.kt`
*   `src/src/main/java/br/edu/ifpe/planify/navigation/NavGraph.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/login/LoginScreen.kt` (Novo)
*   `src/src/main/java/br/edu/ifpe/planify/model/` (Todas as entidades)
*   `src/src/main/java/br/edu/ifpe/planify/data/repository/AuthRepository.kt` (Novo)

## 5. Passo a Passo

### 5.1 Configuração Externa e Dependências
1.  Configurar o projeto no Firebase Console (ou Google Cloud Console) e baixar o `google-services.json`.
2.  Adicionar `implementation("com.google.android.gms:play-services-auth:21.2.0")` e as dependências do Firebase Auth no `build.gradle.kts`.

### 5.2 Adaptação da Arquitetura de Dados (Multi-Usuário)
1.  **Migração do Room:** Adicionar o campo `val usuarioId: String` em todas as entidades (`Cliente`, `Servico`, `Compromisso`, `Notificacao`).
2.  **Filtragem:** Atualizar os DAOs para que as consultas sempre filtrem pelo `usuarioId` do usuário logado (ex: `SELECT * FROM clientes WHERE usuarioId = :userId`).

### 5.3 Implementação do Fluxo de Login
1.  Criar `LoginScreen.kt` com o botão oficial "Sign in with Google".
2.  Criar `AuthViewModel` para gerenciar o estado de autenticação (LOGADO, DESLOGADO, CARREGANDO).
3.  No `NavGraph.kt`, alterar o `startDestination`:
    *   Se o usuário estiver logado -> `Home`.
    *   Se não -> `Login`.

### 5.4 Gerenciamento de Sessão
1.  Utilizar o `FirebaseAuth.getInstance().currentUser` para verificar a sessão na inicialização do app na `MainActivity`.
2.  Implementar a função de "Sair" na tela de Perfil (Plano 05), garantindo que o usuário seja redirecionado para a tela de Login.

## 6. Orientações para o Gemini
*   "Adicione as dependências do Firebase Auth e Google Sign-In ao projeto."
*   "Crie uma tela de Login que seja o novo ponto de entrada do aplicativo."
*   "Refatore os DAOs do Room para suportar múltiplos usuários, adicionando um campo usuarioId em todas as tabelas."

## 7. Cuidados Técnicos
*   **Dados Existentes:** Decidir se os dados criados antes do login (offline/anônimo) serão migrados para a primeira conta que logar ou se serão apagados. Recomendado: Migrar no primeiro login.
*   **Segurança:** Nunca armazenar credenciais ou tokens em texto claro. Usar as bibliotecas oficiais.
*   **Isolamento:** A falha em filtrar por `usuarioId` nos DAOs resultará em vazamento de dados entre contas no mesmo dispositivo.

## 8. Critérios de Aceite
- [ ] O app abre na tela de Login se não houver usuário conectado.
- [ ] O usuário consegue logar com sucesso usando uma conta Google real.
- [ ] O nome e e-mail do usuário aparecem na tela de Perfil.
- [ ] Ao deslogar, o usuário não consegue voltar para a Home sem logar novamente.
- [ ] Dados de uma conta não aparecem quando outra conta é logada.

## 9. Testes
1.  Limpar dados do app. Abrir e verificar se cai no Login.
2.  Logar com a Conta A, cadastrar um cliente.
3.  Deslogar e logar com a Conta B. Verificar se a lista de clientes está vazia.
4.  Relogar com a Conta A e verificar se o cliente cadastrado ainda está lá.

## 10. Git
*   **Branch:** `feature/auth-google`
*   **Commit:** `feat: implementar autenticacao com google e suporte a multi-usuario no Room`
