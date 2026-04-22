# Core Logic Documentation

Este documento descreve a lógica de negócio principal encontrada no pacote `com.nunes.Impulso.core`. Este pacote é responsável por analisar os dados do usuário e tomar decisões sobre as intervenções necessárias para ajudá-lo a atingir seus objetivos.

## Componentes Principais

O pacote `core` consiste nas seguintes classes:

-   **`DecisionEngine.java`**: O cérebro do sistema, que decide qual tipo de intervenção é mais apropriada para um usuário com base no estado atual de seu objetivo.
-   **`EMA.java`**: Calcula a Média Móvel Exponencial (Exponential Moving Average - EMA) do progresso de um objetivo, fornecendo uma visão ponderada do desempenho recente do usuário.
-   **`Streak.java`**: Calcula a sequência atual (streak) de check-ins bem-sucedidos de um usuário.
-   **`SuccessRate.java`**: Calcula a taxa de sucesso geral de um usuário em um período de 14 dias.

---

### `DecisionEngine.java`

Esta classe orquestra as intervenções. O método principal, `interventionDecision`, itera sobre todos os usuários e, para cada um, determina o tipo de intervenção com base no status do seu objetivo.

**Tipos de Intervenção:**

| Tipo               | Gatilho                                                      | Descrição                                                                                                      |
|:-------------------|:-------------------------------------------------------------|:---------------------------------------------------------------------------------------------------------------|
| `Intervention`     | `emaStatus` é "ABANDON"                                      | Acionado quando o usuário parece ter abandonado o objetivo.                                                    |
| `MessageStrategic` | `emaStatus` é "CRITICAL"                                     | Usado quando o usuário está em um ponto crítico e precisa de uma mensagem estratégica para voltar aos trilhos. |
| `MicroAction`      | `emaStatus` é "FALL" ou "UNSTABLE", ou `currentStreak` < 0.5 | Sugere uma pequena ação para ajudar o usuário a recuperar o ímpeto.                                            |
| `IncreaseGoal`     | `emaStatus` é "PROGRESS" e `currentStreak` > 0.8             | Quando o usuário está progredindo de forma consistente, o sistema pode sugerir o aumento da meta.              |
| `null`             | Nenhuma das condições acima                                  | Nenhuma intervenção é necessária.                                                                              |

---

### `EMA.java`

A classe `EMA` calcula a pontuação da Média Móvel Exponencial para um objetivo, o que ajuda a suavizar os dados de check-in diários e a identificar tendências.

**Cálculo da EMA:**

A EMA é calculada usando a seguinte fórmula:

`newEMA = (alpha * value) + ((1 - alpha) * previousEMA)`

Onde:
- `alpha = 2.0 / (14 + 1.0)` (um período de 14 dias)
- `value` é 1 para um check-in concluído, 0 caso contrário.

**Classificação do Estado da EMA:**

O método `classifyEmaState` categoriza o estado do objetivo com base na pontuação da EMA e no último check-in:

| Estado | Condição |
| :--- | :--- |
| `ABANDON` | `currentEma` é nulo ou 0.05. |
| `PROGRESS` | `currentEma` > 0.8 e `currentValue` > 0.5. |
| `CRITICAL` | `currentEma` > 0.5 e `currentValue` < 0.1. |
| `FALL` | `currentEma` < 0.4 e `currentValue` > 0.1. |
| `UNSTABLE` | Nenhuma das condições acima. |

---

### `Streak.java`

Esta classe é responsável por calcular a sequência de dias consecutivos em que um usuário conclui seu check-in.

**Lógica de Cálculo:**

-   **Se o check-in for concluído:** A sequência aumenta. A fórmula `newStreak = currentStreak + p * (1 + alpha * Math.log(currentStreak + 1))` é usada para recompensar sequências mais longas.
-   **Se o check-in não for concluído:** A sequência é reduzida. A fórmula é `newStreak = currentStreak * retain`, onde `retain` é um fator de retenção (atualmente 0.7).

---

### `SuccessRate.java`

A classe `SuccessRate` calcula a porcentagem de check-ins concluídos nos últimos 14 dias.

**Lógica de Cálculo:**

O método `calculateSuccessRate` conta o número de check-ins bem-sucedidos (`successCount`) e o número total de check-ins (`totalChecks`) nos últimos 14 dias e retorna a taxa de sucesso como uma porcentagem.

---

## Fluxo de Dados

1.  **`DailyCheck`**: Os usuários fornecem dados através de check-ins diários.
2.  **`EMA.java`**, **`Streak.java`**, e **`SuccessRate.java`**: Essas classes processam os dados de `DailyCheck` para calcular métricas de desempenho.
3.  **`Goal`**: As métricas calculadas (EMA, streak, etc.) são armazenadas no objeto `Goal` do usuário.
4.  **`DecisionEngine.java`**: O motor de decisão usa as métricas do objeto `Goal` para determinar a intervenção apropriada.
5.  **`Goal.interventionType`**: O tipo de intervenção decidido é salvo de volta no objeto `Goal`.

