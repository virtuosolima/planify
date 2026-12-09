# Prompt: Planejamento das Melhorias e Evolução do Planify

## 1. Contexto

Somos uma equipe de quatro desenvolvedores trabalhando no aplicativo **Planify**, desenvolvido em Android Studio, utilizando Kotlin, Jetpack Compose e Room.

Após gerar e instalar o primeiro APK de release, identificamos diversos problemas de usabilidade e funcionalidades que precisam ser melhoradas.

Nosso objetivo agora é aperfeiçoar o aplicativo, corrigir os problemas identificados e implementar novas funcionalidades, mantendo a estabilidade, a identidade visual e a arquitetura já existentes.

**IMPORTANTE:** Não queremos que você implemente nenhuma alteração nesta etapa. Sua responsabilidade agora é analisar o projeto e criar planos detalhados de execução para cada melhoria solicitada.

## 2. Referências obrigatórias

Antes de elaborar os planos, analise:

- AGENTS.md
- CANVAS.md
- PRD.md
- README.md
- Estrutura atual do projeto Android.
- Arquitetura existente (ViewModels, Repositories, Room e navegação).
- Telas, componentes e funcionalidades já implementados.
- Dependências utilizadas.
- Configurações atuais de tema e identidade visual.

Não presuma que o projeto está exatamente como descrito na documentação. O código atual é a principal referência para identificar o que realmente existe.

## 3. Melhorias solicitadas

Divida as solicitações abaixo em etapas lógicas, organizadas pela melhor ordem de implementação.

### ETAPA 1 — Correção do modo escuro e identidade visual

**Problema:**

O modo escuro está prejudicando completamente a utilização do aplicativo. Diversos textos ficam muito escuros, praticamente com a mesma cor do fundo, dificultando ou impossibilitando a leitura.

**Objetivos:**

- Corrigir o contraste de todos os textos no modo escuro.
- Garantir que os textos principais sejam brancos ou apresentem tonalidade clara adequada.
- Revisar cores de títulos, descrições, campos de formulário, botões, ícones, indicadores e demais elementos.
- Garantir que os componentes tenham contraste adequado em relação aos seus fundos.
- Preservar a identidade visual do Planify.
- Verificar se o modo claro continua funcionando corretamente.

Não basta alterar a cor de alguns textos isolados. Analise a estrutura do tema e identifique a origem do problema.

### ETAPA 2 — Melhoria dos formulários e seleção de datas e horários

**Problema:**

A adição de categorias e pessoas não é intuitiva. Além disso, cadastrar datas e horários é extremamente trabalhoso.

Atualmente, alguns campos exigem que o usuário digite manualmente informações em um formato exato, como:

"14:00, 26/12/2026"

Isso não é adequado para uma aplicação que pretende facilitar a organização de serviços e compromissos.

**Objetivos:**

- Melhorar a experiência de cadastro de categorias.
- Melhorar a experiência de cadastro de pessoas/clientes.
- Revisar os formulários existentes e identificar campos desnecessariamente complicados.
- Substituir a digitação manual de datas por um seletor de calendário.
- Substituir a digitação manual de horários por um seletor de horário.
- Permitir selecionar datas e horários de maneira visual e intuitiva.
- Implementar validações para impedir datas ou horários inválidos.
- Apresentar os valores selecionados em um formato legível.
- Preservar os dados já cadastrados e o funcionamento do Room.

O objetivo é reduzir ao máximo a necessidade de digitação manual em campos que podem utilizar seletores nativos do Android.

### ETAPA 3 — Cancelamento de serviços e clientes

**Problema:**

O aplicativo precisa oferecer maneiras mais adequadas de lidar com cancelamentos.

**Objetivos:**

- Criar uma funcionalidade para cancelar serviços ou compromissos.
- Permitir cancelar ou desativar um cliente, respeitando o histórico de serviços já registrado.
- Diferenciar cancelamento de exclusão definitiva.
- Implementar confirmação antes de realizar um cancelamento.
- Registrar o status do serviço, permitindo identificar serviços ativos e cancelados.
- Exibir visualmente quando um serviço estiver cancelado.
- Evitar que serviços cancelados sejam confundidos com compromissos ativos.
- Preservar o histórico e os dados relacionados ao cliente.

Analise a modelagem atual do banco de dados e proponha a solução mais adequada.

### ETAPA 4 — Notificações relacionadas aos cancelamentos

**Objetivo:**

Criar um sistema de notificações relacionado aos cancelamentos de serviços.

Queremos que, quando um cliente cancelar um serviço, o responsável pelo Planify seja informado.

Analise as possibilidades de implementação considerando a arquitetura atual.

Considere:

- Notificação quando um serviço for cancelado.
- Identificação do cliente e do serviço cancelado.
- Data e horário do compromisso cancelado.
- Possibilidade de visualizar notificações dentro do próprio aplicativo.
- Opção de marcar notificações como lidas.
- Evitar notificações duplicadas.

IMPORTANTE: identifique primeiro quem realiza o cancelamento e como essa informação chega ao aplicativo. Não presuma que os clientes possuem acesso ao Planify ou que existe comunicação entre dispositivos.

Se a funcionalidade depender de um serviço externo, sincronização ou infraestrutura adicional, explique isso no plano antes de propor sua implementação.

### ETAPA 5 — Área de usuário, configurações e preferências

**Objetivo:**

Criar uma área própria para o usuário, acessível por um ícone de perfil no canto superior direito da tela inicial.

Essa área deverá funcionar como uma central de configurações e gerenciamento da conta.

**Objetivos:**

- Adicionar um ícone de perfil no canto superior direito da Home.
- Criar uma nova tela de usuário/configurações.
- Permitir alternar entre modo claro e escuro diretamente pelo aplicativo.
- Salvar a preferência de tema para que ela seja mantida quando o aplicativo for fechado.
- Apresentar informações da conta.
- Permitir editar informações pessoais pertinentes.
- Criar opções para sair da conta.
- Permitir trocar de conta.
- Organizar as configurações em uma interface intuitiva.

Analise quais opções realmente fazem sentido para o Planify e proponha uma organização profissional, sem adicionar configurações desnecessárias.

### ETAPA 6 — Sistema de autenticação e login com Google

**Objetivo:**

Implementar um sistema de autenticação que permita ao usuário entrar no Planify utilizando sua conta Google ou criar uma conta por esse meio.

**Comportamento esperado:**

- No primeiro acesso após a instalação, apresentar uma tela de entrada/autenticação antes da tela principal.
- Permitir autenticação utilizando uma conta Google.
- Permitir que o usuário escolha sua conta Google.
- Manter a sessão do usuário após fechar e abrir o aplicativo.
- Permitir sair da conta.
- Permitir trocar de conta.
- Direcionar o usuário autenticado para a Home.
- Disponibilizar as informações da conta na área de perfil.
- Criar uma experiência de autenticação clara e profissional.

**Análise técnica obrigatória:**

O Planify foi inicialmente projetado para funcionar localmente, sem login e sem sincronização em nuvem.

Portanto, antes de propor a implementação:

1. Analise a arquitetura atual.
2. Verifique as opções técnicas para autenticação Google.
3. Identifique se será necessário Firebase Authentication ou outra solução.
4. Explique quais dependências adicionais seriam necessárias.
5. Identifique quais informações seriam armazenadas localmente e quais seriam enviadas a serviços externos.
6. Analise como os dados locais de diferentes contas seriam separados.
7. Verifique como evitar que uma conta acesse os dados de outra.
8. Identifique configurações externas necessárias, como credenciais OAuth e configuração do projeto.

Não invente credenciais, chaves ou configurações. Não coloque informações sensíveis diretamente no código ou no GitHub.

Se a implementação exigir mudanças arquiteturais importantes, documente os riscos e apresente a solução recomendada antes de implementá-la.

## 4. Organização dos arquivos de saída

Crie os planos na seguinte pasta:

`C:\Users\Thales\AndroidStudioProjects\planify\Docs\output\Planify\`

Utilize a estrutura abaixo, ajustando a divisão caso a análise técnica indique uma organização melhor:

- `00-diagnostico.md`
- `01-modo-escuro.md`
- `02-formularios-data-horario.md`
- `03-cancelamento.md`
- `04-notificacoes.md`
- `05-perfil-e-configuracoes.md`
- `06-login-google.md`
- `README.md`

O README.md deverá funcionar como índice dos planos, apresentando a ordem recomendada de execução, as dependências entre etapas e o objetivo de cada arquivo.

Cada plano deverá ser um documento independente, detalhado e suficientemente claro para ser executado posteriormente por outro desenvolvedor ou pelo Gemini.

## 5. Estrutura obrigatória de cada plano

Cada arquivo deverá conter:

1. **Contexto:** qual problema foi identificado.
2. **Objetivo:** o que deverá ser alcançado.
3. **Diagnóstico atual:** como a funcionalidade está implementada atualmente.
4. **Arquivos envolvidos:** caminhos reais dos arquivos que provavelmente precisarão ser modificados ou criados.
5. **Passo a passo:** sequência detalhada de implementação.
6. **Orientações para o Gemini:** exemplos de solicitações que podem ser utilizadas durante o desenvolvimento.
7. **Cuidados técnicos:** possíveis conflitos com funcionalidades existentes.
8. **Critérios de aceite:** checklist verificável para considerar a etapa concluída.
9. **Testes:** como verificar se a implementação funciona.
10. **Git:** sugestão de branch e commits relacionados à etapa.

Não invente caminhos de arquivos. Primeiro encontre os arquivos reais no projeto.

## 6. Regras obrigatórias

Estas regras devem aparecer nos planos e orientar todas as etapas:

1. **Não implementar nada além do que foi solicitado.** Não acrescente funcionalidades, telas, animações, dependências ou mudanças visuais que não sejam necessárias para cumprir os objetivos descritos.
2. Não remova funcionalidades existentes que estejam funcionando.
3. Não substitua a arquitetura atual sem uma justificativa técnica.
4. Não adicione bibliotecas ou dependências sem explicar sua necessidade.
5. Preserve os dados existentes no banco Room. Alterações de banco devem considerar migrações seguras.
6. Não altere componentes ou telas fora do escopo da etapa.
7. Não utilize dados fictícios na versão final.
8. Centralize textos nos recursos apropriados do projeto.
9. Leia e compreenda os arquivos antes de modificá-los.
10. Explique as mudanças propostas antes da implementação.
11. Se uma alteração provocar erros de compilação, execução ou funcionamento, investigue a causa e corrija os problemas relacionados até que a funcionalidade volte a funcionar.
12. Não considere uma etapa concluída enquanto os testes correspondentes não forem realizados.
13. Não esconda erros com soluções improvisadas, blocos vazios ou remoção de funcionalidades.
14. Preserve as restrições e decisões registradas no AGENTS.md, CANVAS.md e PRD.md, exceto quando uma mudança explicitamente solicitada exigir uma revisão dessas decisões.

## 7. Diretrizes para a criação dos planos

- Analise o projeto real antes de escrever os documentos.
- Divida as tarefas de maneira lógica, evitando planos excessivamente grandes.
- Organize as etapas considerando suas dependências.
- Priorize a correção dos problemas existentes antes de implementar novas funcionalidades.
- Dê preferência a soluções simples, estáveis e compatíveis com a versão atual do projeto.
- Não escreva código nesta etapa.
- Não modifique arquivos existentes do aplicativo.
- Não execute builds nem altere configurações nesta etapa.
- Crie somente os documentos de planejamento solicitados dentro de `Docs/output/Planify/`.

## 8. Resultado esperado

Ao finalizar, quero encontrar uma pasta organizada contendo todos os planos de execução, com instruções técnicas específicas para o Planify.

Os documentos devem permitir que a equipe execute as melhorias gradualmente, compreendendo o que será alterado, por que será alterado e como verificar se funcionou.

**Prioridade máxima: estabilidade, preservação das funcionalidades existentes e respeito absoluto ao escopo solicitado.**