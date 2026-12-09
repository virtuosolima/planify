# Prompt: Execução das Melhorias Planejadas — Planify

## 1. Contexto

O planejamento das melhorias do aplicativo Planify já foi elaborado e está disponível na pasta:

`Docs/output/`

Você deverá utilizar os documentos dessa pasta como roteiro oficial para implementar as melhorias solicitadas.

O projeto utiliza Android Studio, Kotlin, Jetpack Compose e Room.

Sua responsabilidade é implementar as funcionalidades descritas nos planos, corrigir os problemas identificados e garantir que o aplicativo continue funcionando corretamente.

**Não queremos uma nova análise genérica nem novos planos. Queremos a execução técnica dos planos existentes.**

## 2. Leitura obrigatória

Antes de modificar qualquer arquivo:

1. Leia o README.md localizado em `Docs/output/`.
2. Leia integralmente todos os planos existentes nessa pasta.
3. Leia o AGENTS.md, CANVAS.md, PRD.md e README.md da raiz do projeto.
4. Analise a implementação atual das funcionalidades envolvidas.
5. Identifique as dependências entre as etapas.
6. Confira a branch atual e o estado do Git.
7. Verifique se existem alterações não commitadas que precisam ser preservadas.

Não presuma que os planos estão atualizados em relação ao código. Confira os arquivos reais antes de implementar cada alteração.

## 3. Ordem de execução

Execute as etapas na ordem recomendada pelo README.md dos planos.

A prioridade geral é:

1. Correção do modo escuro.
2. Melhoria dos formulários e seletores de data e horário.
3. Implementação do cancelamento de serviços e clientes.
4. Sistema de notificações relacionadas aos cancelamentos.
5. Área de perfil e configurações.
6. Autenticação e login com Google.

Caso o diagnóstico tenha estabelecido uma ordem tecnicamente diferente, siga a ordem documentada, desde que nenhuma solicitação seja descartada.

## 4. Método de implementação

Trabalhe em etapas pequenas e controladas.

Para cada etapa:

### Passo 1 — Preparação

- Leia novamente o plano correspondente.
- Identifique os arquivos envolvidos.
- Confira como a funcionalidade funciona atualmente.
- Identifique possíveis impactos em outras partes do aplicativo.
- Apresente brevemente o que será modificado.

### Passo 2 — Implementação

- Implemente somente o que está descrito no plano.
- Preserve a arquitetura e os padrões existentes.
- Reutilize componentes e funções quando apropriado.
- Evite duplicação de código.
- Não crie dependências desnecessárias.
- Não modifique funcionalidades que não fazem parte da etapa.

### Passo 3 — Verificação

Depois de implementar:

- Execute a compilação do projeto.
- Verifique erros de Kotlin e Jetpack Compose.
- Verifique imports e dependências.
- Teste a navegação entre as telas afetadas.
- Verifique se os dados continuam sendo salvos corretamente.
- Teste a funcionalidade em situações normais e de erro.
- Confira se funcionalidades anteriores continuam funcionando.

### Passo 4 — Correção de problemas

**Esta regra é obrigatória:**

Se alguma alteração provocar um erro, não abandone a implementação e não passe para a próxima etapa.

Você deverá:

1. Identificar a origem do erro.
2. Explicar por que ele aconteceu.
3. Corrigir o código responsável.
4. Executar novamente a compilação.
5. Repetir os testes necessários.
6. Confirmar que o problema foi resolvido.

Continue investigando e corrigindo os erros relacionados à alteração até obter uma implementação funcional.

Não utilize soluções como remover funcionalidades, desativar verificações, ignorar exceções ou esconder mensagens de erro apenas para conseguir compilar.

Se encontrar um problema preexistente e não relacionado à alteração, documente-o e não o modifique silenciosamente.

### Passo 5 — Finalização

Ao concluir cada etapa:

- Confira todos os critérios de aceite do plano.
- Informe quais arquivos foram criados ou modificados.
- Descreva resumidamente o que foi implementado.
- Informe quais testes foram realizados e seus resultados.
- Informe se existe alguma pendência.
- Sugira uma mensagem de commit adequada.

Somente depois de verificar a estabilidade da etapa, prossiga para a seguinte.

## 5. Regras inegociáveis de escopo

Estas regras têm prioridade durante toda a implementação:

**1. Não faça nada que não foi solicitado.**

Não acrescente funcionalidades, telas, animações, botões, campos, configurações ou melhorias estéticas por iniciativa própria.

Se encontrar uma oportunidade de melhoria que não esteja nos planos, apenas informe. Não implemente.

**2. Preserve o que já funciona.**

Não remova funcionalidades existentes, não altere comportamentos sem necessidade e não substitua componentes funcionais apenas por preferência técnica.

**3. Não faça refatorações desnecessárias.**

Modifique somente os arquivos necessários para cumprir cada etapa.

**4. Não adicione dependências sem justificativa.**

Se uma biblioteca for realmente necessária, explique sua finalidade e seu impacto antes de adicioná-la.

**5. Preserve os dados.**

Qualquer alteração no Room deverá considerar os dados já existentes. Não apague o banco de dados para contornar problemas de migração.

**6. Não invente configurações externas.**

Não invente credenciais OAuth, chaves de API, senhas ou configurações de serviços externos.

**7. Não comprometa a segurança.**

Não armazene senhas em texto puro, não exponha credenciais e não envie dados pessoais para serviços externos sem que isso esteja previsto e devidamente configurado.

**8. Não considere uma funcionalidade concluída apenas porque o código foi escrito.**

Ela precisa compilar, executar e apresentar o comportamento esperado.

## 6. Cuidados especiais com autenticação e serviços externos

A implementação do login Google e das notificações pode exigir mudanças importantes na arquitetura original.

Antes de realizar essas mudanças:

- Verifique se a solução proposta no plano é compatível com o projeto.
- Não introduza serviços externos diferentes dos previstos.
- Não altere a persistência local sem necessidade.
- Não misture os dados de diferentes contas.
- Não permita que uma conta acesse os dados de outra.
- Não simule um login real utilizando apenas uma tela visual.
- Não considere notificações locais equivalentes a notificações entre dispositivos.

Se forem necessárias credenciais, configuração de console externo, autorização OAuth ou alguma ação que dependa do desenvolvedor, interrompa somente essa parte, explique exatamente o que falta e aguarde as informações necessárias.

Não invente valores para fazer a implementação parecer concluída.

## 7. Git e organização

- Não trabalhe diretamente na branch main.
- Utilize branches específicas para as etapas.
- Preserve alterações existentes de outros integrantes.
- Não sobrescreva arquivos sem verificar seu conteúdo.
- Organize as alterações em commits pequenos e descritivos.
- Não envie APK, keystore, senhas ou credenciais ao GitHub.
- Não faça push, merge ou publicação de release sem autorização.

Sugestões de branches:

- `fix/tema-escuro`
- `feature/formularios-data-horario`
- `feature/cancelamento-servicos`
- `feature/notificacoes`
- `feature/perfil-configuracoes`
- `feature/login-google`

Adapte os nomes caso a equipe já tenha branches correspondentes.

## 8. Relatório de conclusão

Ao finalizar cada etapa, apresente um relatório contendo:

1. Nome da etapa concluída.
2. Problema original.
3. Solução implementada.
4. Arquivos modificados.
5. Testes executados.
6. Resultado da compilação.
7. Problemas encontrados e respectivas correções.
8. Pendências, caso existam.
9. Sugestão de commit.

Ao finalizar todas as etapas, apresente também um resumo geral das alterações realizadas.

## 9. Objetivo final

Entregar uma versão aprimorada do Planify, com as funcionalidades solicitadas implementadas, interface intuitiva, boa acessibilidade visual, dados preservados e funcionamento estável.

**A prioridade não é terminar rapidamente. É terminar corretamente.**

Não avance sacrificando a qualidade de uma etapa para começar outra.

Não implemente nada além do escopo autorizado.

Se uma alteração introduzir erros, corrija-os e teste novamente antes de considerar o trabalho concluído.