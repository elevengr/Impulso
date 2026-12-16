[PT-BR](README.md) | **English**

# Impulso

REST API for habit/goal tracking with daily check-ins. It tracks user consistency, computes behavior metrics (streak/EMA), and uses a neural agent to recommend the most suitable intervention.

## Project status

> **Early-stage prototype/MVP — incomplete.** This repository is not production-ready.

- **Does not run out of the box**: there is no `application.properties`/`yml` under `src/main/resources` (only `db/`) and no Flyway/Liquibase configured in `pom.xml`; SQL scripts in `db/V1–V5` must be applied manually.
- **Minimal API**: only user sign-up/login, goal creation, and check-in complete/list. No full CRUD for goals/users.
- **Incomplete authentication**: JWT is generated/parsed (`jjwt`), but there is no Spring Security or authorization filter configured; endpoint protection is manual.
- **Core not wired in**: `StreakService` and `AgentService/NeuralAgent` exist but are not connected to the check-in flow; `AgentService.processAction` does not persist the intervention; `DailyCheckService` keeps mutable state in the service and does not guard against duplicate same-day check-ins.
- **Code/docs inconsistencies**: `src/main/docs` describes old classes that no longer exist in code; there is a stray `controller/teste.java` file; the package is named `exeptions`.
- **No delivery guarantees**: only the default test (`ImpulsoApplicationTests`), no CI, no Docker/compose, and no license file.

## Product vision

Impulso is designed to help people stick with their goals over time, going beyond a simple "done" checkbox. The idea is to track real usage patterns (consistency, failures, energy/timing, streak) and respond with personalized interventions — from celebration to support or challenge — to improve long-term adherence.

## Features

- User sign-up and login with JWT authentication.
- Per-user goal creation.
- Daily check-in creation and listing.
- Consistency metrics (EMA for streak, success, failure, and energy).
- Neural agent (MLP) that classifies context and suggests an intervention.

## Stack

- Java 21
- Spring Boot 4.0.2 (Spring Web MVC, Spring Data JPA, Validation)
- PostgreSQL
- JWT (`io.jsonwebtoken:jjwt`)
- Lombok
- Maven (wrapper included)

## Project structure

```text
.
└── Impulso/                  # Spring Boot application
    ├── pom.xml
    ├── src/main/java/com/nunes/Impulso/
    │   ├── controller/       # REST endpoints
    │   ├── service/          # Application logic
    │   ├── core/             # NeuralAgent, AgentService, StreakService
    │   ├── domain/           # JPA entities (users, goal, daily_check, neural_model)
    │   ├── repository/       # Spring Data repositories
    │   ├── security/         # JWT generation/validation
    │   └── exeptions/        # Business exceptions and global handler
    ├── src/main/resources/db/ # SQL scripts (V1-V5)
    └── src/main/docs/         # Internal docs (may be outdated)
```

## Getting started

### Prerequisites

- JDK 21+
- PostgreSQL
- Maven (or use the `./mvnw` wrapper)

### Configuration

The repository does not include `application.properties`. Create `Impulso/src/main/resources/application.properties` with your database/app settings (example):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/impulso
spring.datasource.username=your_user
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=validate

# Adjust according to the project's security implementation
jwt.secret=a-secret-key-with-enough-length
```

> SQL scripts are under `src/main/resources/db/` (V1–V5). Apply them to your database according to your migration strategy.

### Run the app

```bash
cd Impulso
./mvnw spring-boot:run
```

The API starts by default at `http://localhost:8080`.

## API (main endpoints)

| Method | Route | Description | Auth |
|---|---|---|---|
| `POST` | `/user/create` | Creates a user and returns a JWT | No |
| `GET` | `/user/login` | Login by email and returns a JWT | No |
| `POST` | `/goal/create` | Creates a goal for the authenticated user | Bearer |
| `POST` | `/daily-check/complete` | Registers the daily check-in | Bearer |
| `GET` | `/daily-check/search` | Lists the user's check-ins | Bearer |

### Examples

Create user:
```bash
curl -X POST http://localhost:8080/user/create \
  -H "Content-Type: application/json" \
  -d '{"name":"Maria Silva","email":"maria@example.com"}'
```

Create goal (with token):
```bash
curl -X POST http://localhost:8080/goal/create \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN>" \
  -d '{"name":"Read 20 min","description":"Daily reading","preferenceTime":"20:00:00"}'
```

Complete check-in:
```bash
curl -X POST http://localhost:8080/daily-check/complete \
  -H "Authorization: Bearer <TOKEN>"
```

## Intelligent core

- `StreakService`: updates goal metrics (consistency/success/failure/streak/energy EMAs) on each check-in.
- `NeuralAgent` / `AgentService`: a feedforward neural network (6 inputs, hidden layer, 5 outputs) that suggests an intervention: `Enthusiastic Celebration`, `Gentle Nudge`, `Aggressive Challenge`, `Empathic Support`, or `Quiet Mode`. Weights can be persisted/loaded from the database (`neural_model`).

## Tests

```bash
cd Impulso
./mvnw test
```

## License

No license file is currently defined in this repository. Before using/distributing, add a license (for example, by adding a `LICENSE` file).
