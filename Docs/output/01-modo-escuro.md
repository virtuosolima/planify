# Plano 01 — Correção do Modo Escuro e Identidade Visual

## 1. Contexto
O modo escuro atual apresenta problemas críticos de legibilidade. Textos secundários e placeholders utilizam cores fixas escuras que se misturam ao fundo (`#121212`), impossibilitando a navegação fluida e o preenchimento de formulários.

## 2. Objetivo
Garantir que a interface do Planify seja totalmente acessível em ambos os temas, utilizando o sistema de cores semânticas do Material 3, mantendo a identidade visual baseada no "Azul Planify" sem sacrificar o contraste.

## 3. Diagnóstico Atual
*   **Theme.kt:** O `DarkColorScheme` está definido, mas as telas e componentes não consomem `MaterialTheme.colorScheme` de forma consistente.
*   **Color.kt:** Possui cores fixas como `TextPrimary` e `TextSecondary` que não se adaptam ao tema.
*   **CommonComponents.kt:** O `PlanifyTextField` possui cores de borda e placeholder fixas (`PrimaryBlue` e `Color(0xFF333333)`), o que quebra no modo escuro.
*   **HomeScreen.kt:** Algumas cores de ícones e textos em `SummaryCard` e `AppointmentItem` estão hardcoded.

## 4. Arquivos Envolvidos
*   `src/src/main/java/br/edu/ifpe/planify/ui/theme/Color.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/theme/Theme.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/components/CommonComponents.kt`
*   `src/src/main/java/br/edu/ifpe/planify/ui/screens/home/HomeScreen.kt`

## 5. Passo a Passo

### 5.1 Refatoração de Cores Semânticas
1.  No `Color.kt`, manter as cores da marca (brand colors), mas evitar usá-las diretamente nos componentes de texto comuns.
2.  No `Theme.kt`, revisar o `DarkColorScheme`:
    *   `onBackground` e `onSurface` devem ser `Color.White` ou cinza muito claro.
    *   `surfaceVariant` e `onSurfaceVariant` devem ser configurados para textos secundários.

### 5.2 Ajuste nos Componentes Comuns
1.  Em `CommonComponents.kt`, modificar o `PlanifyTextField`:
    *   Substituir `PrimaryBlue` fixo por `MaterialTheme.colorScheme.primary`.
    *   Substituir o placeholder `Color(0xFF333333)` por `MaterialTheme.colorScheme.onSurfaceVariant`.
    *   Garantir que as cores do `OutlinedTextFieldDefaults.colors` utilizem o `colorScheme`.

### 5.3 Revisão das Telas
1.  Na `HomeScreen.kt`:
    *   `SummaryCard`: Garantir que o valor use uma cor legível (atualmente usa `PrimaryBlue` fixo).
    *   `AppointmentItem`: O divisor e os textos de descrição devem usar `onSurface` e `onSurfaceVariant`.
2.  Na `CompromissoFormScreen.kt`:
    *   Revisar o fundo do `Column` (atualmente fixo em `Color(0xFFF8F9FA)`). Deve usar `MaterialTheme.colorScheme.background`.

## 6. Orientações para o Gemini
*   "Refatore o arquivo Color.kt e Theme.kt para garantir que as cores de texto (onBackground, onSurface, onSurfaceVariant) tenham contraste > 4.5:1 no modo escuro."
*   "Atualize o componente PlanifyTextField em CommonComponents.kt para usar cores do MaterialTheme.colorScheme em vez de cores estáticas."

## 7. Cuidados Técnicos
*   **Cuidado:** Não alterar o `PrimaryBlue` no modo claro, pois ele é a base da identidade visual da marca.
*   **StatusBar:** Verificar se `isAppearanceLightStatusBars` no `Theme.kt` está invertendo corretamente para que os ícones da barra de status fiquem brancos no modo escuro.

## 8. Critérios de Aceite
- [ ] Textos secundários legíveis em fundo preto/grafite.
- [ ] Placeholders visíveis nos formulários em modo escuro.
- [ ] Barra de status legível em ambos os modos.
- [ ] Cores da marca preservadas em elementos de destaque (botões e AppBar).

## 9. Testes
1.  Alternar o sistema para Modo Escuro nas configurações do Android.
2.  Abrir a tela de "Novo Agendamento" e verificar se o rótulo do campo é visível antes e depois do foco.
3.  Verificar se o fundo da lista na Home não está "lavado" ou com contraste insuficiente com os cards.

## 10. Git
*   **Branch:** `fix/modo-escuro-contraste`
*   **Commit:** `fix: ajustar contraste e cores semanticas para modo escuro`
