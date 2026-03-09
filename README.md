# tesrt111

> **Owner:** group:default/team-transformation | **System:** system:default/examples | **Status:** Experimental

123

## Quick Start

```bash
git clone https://github.com/company/tesrt111
cd tesrt111

# Run with dev profile (H2 in-memory DB)
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Service starts at: http://localhost:8080
# Swagger UI:        http://localhost:8080/swagger-ui.html
# Health check:      http://localhost:8080/actuator/health
```

## Tech Stack

| | |
|---|---|
| **Language** | Java 17 |
| **Framework** | Spring Boot 3.2.3 |
| **Build** | maven |
| **Database** | postgresql |
| **Container** | Docker → Kubernetes (`development` namespace) |

## API Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/v1/items` | List items (paginated) |
| `GET` | `/v1/items/{id}` | Get item by ID |
| `POST` | `/v1/items` | Create item |
| `PUT` | `/v1/items/{id}` | Update item |
| `DELETE` | `/v1/items/{id}` | Delete item |

Full spec: [`openapi.yaml`](./openapi.yaml) · Swagger UI at `/swagger-ui.html`

## Health Endpoints

| Endpoint | Purpose |
|---|---|
| `GET /actuator/health` | Kubernetes liveness probe |
| `GET /actuator/health/readiness` | Kubernetes readiness probe |
| `GET /actuator/metrics` | Prometheus scrape target |

## CI/CD

| Branch | Action |
|---|---|
| PR → any branch | Checkstyle + SpotBugs + Tests + SonarQube + Snyk |
| Merge → `develop` | Docker build → push → DEV namespace deploy |
| Merge → `main` | Docker build → Trivy scan → PROD namespace deploy |

## Project Structure

```
src/
├── main/java/com/company/tesrt111/
│   ├── Application.java          ← Entry point
│   ├── controller/               ← REST controllers
│   ├── service/                  ← Business logic
│   ├── repository/               ← Spring Data JPA
│   ├── model/                    ← JPA entities
│   ├── dto/                      ← Request/Response DTOs
│   └── exception/                ← Global exception handler
└── test/                         ← Unit + integration tests
```

## Renaming the Domain Entity

The generated project uses `Item` as a placeholder domain entity. To rename it:

1. Find+replace `Item` → `YourEntity` in all Java files
2. Find+replace `item` → `yourEntity` (camelCase) in all Java files
3. Update `openapi.yaml` paths and schemas
4. Rename database table in `application.yml`
