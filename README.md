**PT-BR** | [English](README.en.md)

# Impulso

API REST para acompanhamento de metas e check-ins diários. O sistema registra a consistência do usuário, calcula métricas de comportamento (streak/EMA) e usa um agente neural para sugerir o tipo de intervenção mais adequado.

## Status do projeto

> **Protótipo/MVP em estágio inicial — incompleto.** Este repositório ainda não está pronto para uso em produção.

- **Não executa "out of the box"**: não há `application.properties`/`yml` em `src/main/resources` (apenas `db/`) e não há Flyway/Liquibase configurado no `pom.xml`; os scripts SQL em `db/V1–V5` precisam ser aplicados manualmente.
- **API mínima**: apenas criação/login de usuário, criação de meta e completar/listar check-ins. Não há CRUD completo de metas/usuários.
- **Autenticação incompleta**: o JWT é gerado/extraído (`jjwt`), mas não há Spring Security nem filtro de autorização configurado; a proteção dos endpoints é manual.
- **Núcleo não integrado**: `StreakService` e `AgentService/NeuralAgent` existem, mas não estão ligados ao fluxo de check-in; `AgentService.processAction` não persiste a intervenção; `DailyCheckService` mantém estado mutável no service e não trata check-in duplicado no mesmo dia.
- **Inconsistências no código/docs**: `src/main/docs` descreve classes antigas que não existem no código; há arquivo solto `controller/teste.java`; o pacote está nomeado como `exeptions`.
- **Sem garantias de entrega**: apenas o teste padrão (`ImpulsoApplicationTests`), sem CI, sem Docker/compose e sem arquivo de licença.

## Visão do produto

O Impulso foi pensado para ajudar pessoas a manterem metas no dia a dia, indo além de um simples "marquei como feito". A proposta é acompanhar o padrão real de uso (constância, falhas, energia/horário, recorrência) e reagir com intervenções personalizadas — de celebração a apoio ou desafio — para aumentar a chance de continuidade.

## Funcionalidades

- Cadastro e login de usuário com autenticação JWT.
- Criação de metas por usuário.
- Registro e consulta de check-ins diários.
- Cálculo de métricas de consistência (EMA de streak, sucesso, falhas e energia).
- Agente neural (MLP) que classifica o contexto e sugere uma intervenção.

## Stack

- Java 21
- Spring Boot 4.0.2 (Spring Web MVC, Spring Data JPA, Validation)
- PostgreSQL
- JWT (`io.jsonwebtoken:jjwt`)
- Lombok
- Maven (wrapper incluído)

## Estrutura do projeto

```text
.
└── Impulso/                  # Aplicação Spring Boot
    ├── pom.xml
    ├── src/main/java/com/nunes/Impulso/
    │   ├── controller/       # Endpoints REST
    │   ├── service/          # Regras de aplicação
    │   ├── core/             # NeuralAgent, AgentService, StreakService
    │   ├── domain/           # Entidades JPA (users, goal, daily_check, neural_model)
    │   ├── repository/       # Repositórios Spring Data
    │   ├── security/         # Geração/validação de JWT
    │   └── exeptions/        # Exceções de negócio e handler global
    ├── src/main/resources/db/ # Scripts SQL (V1-V5)
    └── src/main/docs/         # Documentação interna (pode estar desatualizada)
```

## Como executar

### Pré-requisitos

- JDK 21+
- PostgreSQL
- Maven (ou use o wrapper `./mvnw`)

### Configuração

O repositório não inclui `application.properties`. Crie o arquivo `Impulso/src/main/resources/application.properties` com as configurações do banco e da aplicação (exemplo):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/impulso
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=validate

# Ajuste conforme a implementação de segurança do projeto
jwt.secret=uma-chave-secreta-com-tamanho-suficiente
```

> Os scripts SQL estão em `src/main/resources/db/` (V1–V5). Aplique-os no banco conforme a sua estratégia de migração.

### Rodando a aplicação

```bash
cd Impulso
./mvnw spring-boot:run
```

A API sobe por padrão em `http://localhost:8080`.

## API (endpoints principais)

| Método | Rota | Descrição | Auth |
|---|---|---|---|
| `POST` | `/user/create` | Cria usuário e retorna JWT | Não |
| `GET` | `/user/login` | Login por e-mail e retorna JWT | Não |
| `POST` | `/goal/create` | Cria uma meta para o usuário autenticado | Bearer |
| `POST` | `/daily-check/complete` | Registra o check-in diário | Bearer |
| `GET` | `/daily-check/search` | Lista check-ins do usuário | Bearer |

### Exemplos

Criar usuário:
```bash
curl -X POST http://localhost:8080/user/create \
  -H "Content-Type: application/json" \
  -d '{"name":"Maria Silva","email":"maria@exemplo.com"}'
```

Criar meta (com token):
```bash
curl -X POST http://localhost:8080/goal/create \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN>" \
  -d '{"name":"Ler 20 min","description":"Leitura diária","preferenceTime":"20:00:00"}'
```

Completar check-in:
```bash
curl -X POST http://localhost:8080/daily-check/complete \
  -H "Authorization: Bearer <TOKEN>"
```

## Núcleo inteligente

- `StreakService`: atualiza métricas da meta (EMA de consistência, sucesso, falhas, streak e energia) a cada check-in.
- `NeuralAgent` / `AgentService`: rede neural feedforward (6 entradas, camada oculta, 5 saídas) que sugere uma intervenção: `Enthusiastic Celebration`, `Gentle Nudge`, `Aggressive Challenge`, `Empathic Support` ou `Quiet Mode`. Os pesos podem ser persistidos/carregados do banco (`neural_model`).

## Testes

```bash
cd Impulso
./mvnw test
```

## Licença

Nenhum arquivo de licença foi definido neste repositório no momento. Antes de usar/distribuir, defina uma licença (por exemplo, adicionando um arquivo `LICENSE`).
