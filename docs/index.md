# tesrt111

> **Owner:** group:default/team-transformation | **Version:** 1.0.0 | **Status:** Experimental

123

## Quick Links

| Resource | Link |
|---|---|
| Repository | [GitHub](https://github.com/company/tesrt111) |
| OpenAPI Spec | `/v3/api-docs` or [Swagger UI](/swagger-ui.html) |
| CI/CD | [GitHub Actions](https://github.com/company/tesrt111/actions) |
| Kubernetes | Namespace: `development` |

## Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot 3.2.3
- **Build:** maven
- **Database:** postgresql
- **Container:** Docker on Kubernetes

## Running Locally

```bash
git clone https://github.com/company/tesrt111
cd tesrt111
mvn spring-boot:run -Dspring-boot.run.profiles=dev
# Service starts at http://localhost:8080
```

## Health Endpoints

| Endpoint | Purpose |
|---|---|
| `GET /actuator/health` | Kubernetes liveness probe |
| `GET /actuator/health/readiness` | Kubernetes readiness probe |
| `GET /actuator/info` | Build info + version |
| `GET /actuator/metrics` | Prometheus scrape target |

## CI/CD

- **On PR →** Checkstyle + SpotBugs + Tests + SonarQube + Snyk
- **On `develop` merge →** Docker build → DEV namespace deploy
- **On `main` merge →** Docker build → Trivy scan → PROD namespace deploy
