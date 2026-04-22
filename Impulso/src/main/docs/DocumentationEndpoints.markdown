# Documentação de Endpoints da API

Este documento detalha os endpoints da API disponíveis na aplicação Impulso.

---

## User Controller

**Caminho base:** `/user`

### Criar Usuário

-   **Endpoint:** `POST /user/create`
-   **Descrição:** Cria um novo usuário no sistema.
-   **Corpo da Requisição:**
    ```json
    {
        "name": "string",
        "email": "string",
        "password": "string"
    }
    ```
-   **Resposta de Sucesso:**
    -   **Código:** 201 Created
    -   **Corpo:** "User created"

### Login do Usuário

-   **Endpoint:** `GET /user/login`
-   **Descrição:** Autentica um usuário e retorna um token JWT.
-   **Corpo da Requisição:**
    ```json
    {
        "email": "string"
    }
    ```
-   **Resposta de Sucesso:**
    -   **Código:** 200 OK
    -   **Corpo:** Token JWT (String)

---

## Goal Controller

**Caminho base:** `/goal`

### Criar Meta

-   **Endpoint:** `POST /goal/create`
-   **Descrição:** Cria uma nova meta para o usuário autenticado.
-   **Cabeçalhos:**
    -   `Authorization`: `Bearer <token>`
-   **Corpo da Requisição:**
    ```json
    {
        "description": "string",
        "category": "string",
        "goalValue": "number",
        "goalType": "string"
    }
    ```
-   **Resposta de Sucesso:**
    -   **Código:** 201 Created
    -   **Corpo:** "Goal created"

---

## Daily Check Controller

**Caminho base:** `/daily-check`

### Completar Check-in Diário

-   **Endpoint:** `POST /daily-check/complete`
-   **Descrição:** Marca o check-in diário como concluído para o usuário autenticado.
-   **Cabeçalhos:**
    -   `Authorization`: `Bearer <token>`
-   **Resposta de Sucesso:**
    -   **Código:** 201 Created
    -   **Corpo:** "Daily check completed"

### Buscar Check-ins Diários

-   **Endpoint:** `GET /daily-check/search`
-   **Descrição:** Retorna uma lista de todos os check-ins diários para o usuário autenticado.
-   **Cabeçalhos:**
    -   `Authorization`: `Bearer <token>`
-   **Resposta de Sucesso:**
    -   **Código:** 200 OK
    -   **Corpo:** Uma lista de objetos `DailyCheck`.
        ```json
        [
            {
                "id": "uuid",
                "checkDate": "timestamp",
                "completed": "boolean",
                "goal": { ... }
            }
        ]
        ```