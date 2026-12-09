# Plano 02 — Melhoria dos Formulários e Seletores de Data/Hora

## 1. Contexto
Atualmente, o cadastro de compromissos exige que o usuário digite manualmente a data e a hora em formatos específicos (`DD/MM/AAAA` e `HH:mm`). Isso é propenso a erros de digitação, causa falhas no parsing do `LocalDate/LocalTime` e oferece uma experiência de uso ultrapassada.

## 2. Objetivo
Substituir a entrada de texto manual por seletores visuais nativos do Android (DatePicker e TimePicker do Material 3), garantindo que o usuário sempre forneça dados válidos e de forma intuitiva.

## 3. Diagnóstico Atual
*   **CompromissoFormScreen.kt:** Utiliza `PlanifyTextField` com `mutableStateOf("")` para `dataStr` e `horarioStr`. O parsing é feito no clique do botão "Confirmar", o que pode gerar exceções se o formato estiver incorreto.
*   **Validação:** Não há feedback visual imediato para formatos inválidos, apenas um bloco `try-catch` genérico.

## 4. Arquivos Envolvidos
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/compromisso/CompromissoFormScreen.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/components/CommonComponents.kt`

## 5. Passo a Passo

### 5.1 Implementação do DatePicker e TimePicker
1.  Na `CompromissoFormScreen.kt`, importar `rememberDatePickerState`, `DatePickerDialog`, `rememberTimePickerState` e `TimePickerDialog` (ou equivalentes Material 3).
2.  Criar estados para controlar a visibilidade dos diálogos (`showDatePicker` e `showTimePicker`).
3.  Modificar os campos de Data e Hora para serem `readOnly = true`.
4.  Adicionar um `Modifier.clickable` ou usar o `onValueChange` interceptado para abrir os diálogos ao tocar nos campos.

### 5.2 Melhoria na UX de Categorias e Pessoas
1.  Revisar o `ExposedDropdownMenuBox` para Clientes e Serviços.
2.  Garantir que, ao selecionar um serviço, o campo de valor seja preenchido automaticamente com o preço padrão (já implementado, mas validar consistência).
3.  Adicionar um ícone de calendário e relógio como `trailingIcon` nos campos de data/hora no `PlanifyTextField`.

### 5.3 Validação e Formatação
1.  Exibir a data formatada de forma amigável (ex: "25 de Dez, 2026") após a seleção, mas manter o objeto `LocalDate` no estado do ViewModel/Screen.
2.  Impedir a seleção de datas retroativas para novos compromissos, se fizer sentido para o negócio.

## 6. Orientações para o Gemini
*   "Substitua os campos de texto de data e hora em CompromissoFormScreen.kt por componentes que abram o DatePickerDialog e TimePickerDialog do Material 3 ao serem clicados."
*   "Atualize o estado do formulário para armazenar objetos LocalDate e LocalTime diretamente, em vez de Strings, para evitar erros de parsing."

## 7. Cuidados Técnicos
*   **Material 3:** O `TimePicker` do Material 3 ainda pode exigir `@OptIn(ExperimentalMaterial3Api::class)`.
*   **Configuração de Localidade:** Garantir que o DatePicker utilize o padrão brasileiro (calendário iniciando na segunda/domingo conforme SO).

## 8. Critérios de Aceite
- [ ] Não é mais possível digitar texto livre nos campos de data e hora.
- [ ] O calendário abre corretamente ao tocar no campo de data.
- [ ] O seletor de relógio abre corretamente ao tocar no campo de hora.
- [ ] O valor do serviço é carregado automaticamente ao selecionar no dropdown.

## 9. Testes
1.  Abrir o formulário de compromisso.
2.  Tentar selecionar uma data e verificar se o campo atualiza.
3.  Tentar salvar um compromisso e verificar se ele aparece na Home no dia correto.

## 10. Git
*   **Branch:** `feature/seletores-nativos`
*   **Commit:** `feat: implementar DatePicker e TimePicker nos formularios`
