# Documentação das Entidades de Domínio

Este documento descreve as entidades de domínio do projeto Impulso, que representam a estrutura de dados principal da aplicação.

---

## Visão Geral

O domínio é composto por três entidades principais:

-   **`Users`**: Representa um usuário do sistema.
-   **`Goal`**: Representa uma meta que um usuário está tentando alcançar.
-   **`DailyCheck`**: Representa um check-in diário feito por um usuário para uma meta específica.

Abaixo está um detalhamento de cada entidade e seus relacionamentos.

---

### `Users`

A entidade `Users` armazena informações sobre os usuários cadastrados.

**Tabela:** `users`

| Atributo        | Tipo     | Anotações de Validação                          | Descrição                                                    |
|:----------------|:---------|:------------------------------------------------|:-------------------------------------------------------------|
| `id`            | `UUID`   | `@Id`, `@GeneratedValue`                        | Identificador único do usuário.                              |
| `name`          | `String` | `@NotBlank`, `@Size(min=3, max=50)`, `@Pattern` | Nome do usuário.                                             |
| `email`         | `String` | `@NotBlank`, `@Email`, `@Size(max=150)`         | Endereço de e-mail do usuário (usado para login).            |
| `preferredTime` | `String` | `@NotBlank`, `@Size(min=5, max=10)`             | Horário preferido do usuário para notificações ou lembretes. |

---

### `Goal`

A entidade `Goal` representa uma meta específica de um usuário. Cada meta está associada a um único usuário.

**Tabela:** `goal`

| Atributo           | Tipo      | Descrição                                                            |
|:-------------------|:----------|:---------------------------------------------------------------------|
| `id`               | `UUID`    | Identificador único da meta.                                         |
| `name`             | `String`  | Nome da meta.                                                        |
| `description`      | `String`  | Descrição detalhada da meta.                                         |
| `currentStreak`    | `Double`  | A sequência atual de check-ins concluídos.                           |
| `emaScore`         | `Double`  | A pontuação da Média Móvel Exponencial (EMA).                        |
| `emaStatus`        | `String`  | O estado atual da meta com base na EMA (ex: "PROGRESS", "CRITICAL"). |
| `difficulty`       | `Integer` | O nível de dificuldade da meta.                                      |
| `interventionType` | `String`  | O tipo de intervenção sugerido pelo `DecisionEngine`.                |
| `user`             | `Users`   | A entidade de usuário à qual esta meta pertence.                     |

**Relacionamentos:**

-   **`@ManyToOne` com `Users`**: Muitas metas (`Goal`) podem pertencer a um usuário (`Users`). A chave estrangeira é a coluna `user_id`.

---

### `DailyCheck`

A entidade `DailyCheck` registra o progresso diário de um usuário em relação a uma meta.

**Tabela:** `daily_check`

| Atributo    | Tipo        | Descrição                                                        |
|:------------|:------------|:-----------------------------------------------------------------|
| `id`        | `UUID`      | Identificador único do check-in.                                 |
| `checkDate` | `Timestamp` | A data e hora em que o check-in foi realizado.                   |
| `completed` | `Boolean`   | `true` se a tarefa do dia foi concluída, `false` caso contrário. |
| `user`      | `Users`     | O usuário que realizou o check-in.                               |
| `goal`      | `Goal`      | A meta associada a este check-in.                                |

**Relacionamentos:**

-   **`@ManyToOne` com `Users`**: Muitos check-ins podem pertencer a um usuário.
-   **`@ManyToOne` com `Goal`**: Muitos check-ins podem pertencer a uma meta.