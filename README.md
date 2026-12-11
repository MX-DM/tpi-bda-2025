# tpi-bda-2025
# Container Transport System

A Java-based microservices backend for managing freight container transportation, from customer requests and route planning to truck assignment, shipment tracking, and final delivery.

![Java 21](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql&logoColor=white)
![Keycloak](https://img.shields.io/badge/Keycloak-24-4D4D4D?logo=keycloak&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)

## Overview

The system coordinates the transportation of physical shipping containers between customer locations, using intermediate depots when necessary. It separates transport request management from logistics operations into two Spring Boot microservices, each backed by its own relational database.

The project demonstrates distributed business logic, REST API design, service-to-service authentication, external API integration, and reproducible containerized deployment.

## Key features

- **Transport request management:** create and edit draft requests, schedule shipments, and manage customers and their containers.
- **Route planning:** generate direct or multi-leg routes with intermediate depots or waypoints, using configurable distance thresholds and a heuristic for depot selection.
- **Google Maps integration:** retrieve road distances and travel durations through the Google Distance Matrix API.
- **Cost and time estimation:** calculate transportation costs based on cargo weight, volume, distance, fuel consumption, truck operating costs, tariffs, and depot storage fees.
- **Fleet management:** manage trucks, carriers, availability, and capacity-based vehicle eligibility; assign trucks and carriers to route legs.
- **Shipment lifecycle tracking:** record trip start and completion, maintain status histories, synchronize container and request states, and calculate actual delivery costs and durations.
- **Access control:** authenticate API requests with Keycloak-issued JWTs and enforce role-based and resource ownership checks.

## Architecture

```mermaid
flowchart LR
    Client[API Client] -->|REST / JWT| GW[Spring Cloud Gateway]

    subgraph Stack[Docker Compose network]
        GW -->|/api/solicitudes| REQ[Request Service]
        GW -->|/api/logistica| LOG[Logistics Service]
        GW -->|/auth| KC[Keycloak]
        REQ -->|Authenticated REST| GW
        LOG -->|Authenticated REST| GW
        REQ --> RDB[(Requests DB)]
        LOG --> LDB[(Logistics DB)]
        KC --> KDB[(Identity DB)]
    end

    LOG -->|Distance and duration| Maps[Google Distance Matrix API]
```

The API Gateway is the public entry point. Both business services communicate synchronously over REST through the gateway, using OAuth 2.0 service accounts for internal calls. Each service owns its persistence layer; Keycloak also uses a separate MySQL instance.

| Component | Responsibility | Default port |
| --- | --- | --- |
| `ApiGateway` | Request routing, JWT validation, and authentication proxy | `8080` (host) |
| `ms-solicitudes` | Customers, containers, transport requests, and lifecycle state | `8083` (internal) |
| `ms-logistica` | Routes, route legs, fleet, carriers, depots, tariffs, and delivery calculations | `8084` (internal) |
| Keycloak | Identity management, token issuance, and roles | `8080` (internal) |
| MySQL | Three isolated database containers for requests, logistics, and identity | `3306` (internal) |

The Docker Compose stack defines seven containers connected by a shared bridge network. Only the API Gateway publishes a host port in the supplied configuration.

## Transport workflow

1. A customer creates a draft transport request, including the container's dimensions, weight, origin, and destination.
2. When the request is scheduled, the Request Service calls the Logistics Service to generate a route and return estimated costs and travel times.
3. The Logistics Service retrieves distance and duration data, identifies eligible trucks, applies current tariffs, and generates route legs. Long routes can include intermediate stops.
4. An operator assigns a truck and carrier to a route leg. The carrier records the beginning and end of the trip.
5. The Logistics Service notifies the Request Service of transit, depot arrival, and delivery events through authenticated REST calls.
6. After all route legs are completed, actual delivery costs and durations are calculated and returned to the Request Service.

## Technology stack

| Area | Technologies |
| --- | --- |
| Backend | Java 21, Spring Boot 3, Spring MVC |
| API Gateway | Spring Cloud Gateway |
| Security | Keycloak 24, Spring Security, OAuth 2.0, JWT |
| Persistence | MySQL 8, Spring Data JPA, Hibernate |
| Integrations | Spring RestClient, WebClient, Google Distance Matrix API |
| API documentation | Springdoc OpenAPI, Swagger UI |
| Infrastructure | Docker, Docker Compose, multi-stage Dockerfiles |
| Build and testing | Maven, JUnit 5, Mockito, H2, MockWebServer |

## Authentication and authorization

The `bda-realm` Keycloak realm defines five roles:

| Role | Access |
| --- | --- |
| `CLIENTE` | Create, schedule, and access owned transport requests and containers |
| `OPERADOR` | Manage logistics resources, monitor pending containers, and assign transport resources |
| `TRANSPORTISTA` | View assigned trips and record their progress |
| `ADMIN` | Access administrative and operational endpoints |
| `INTERNAL_SERVICE` | Execute protected service-to-service operations |

The gateway validates bearer JWTs for protected API routes. Each business service applies method-level authorization using roles extracted from JWT claims, with additional ownership checks where applicable.

Internal communication uses the OAuth 2.0 client credentials grant. Each microservice has a dedicated Keycloak client and caches its access token until shortly before expiration.

## Getting started

### Prerequisites

- Docker Engine or Docker Desktop with Docker Compose v2.
- A Google Maps Platform API key authorized to use the Distance Matrix API for live route calculations.
- Port `8080` available on the host.

### Run with Docker Compose

From the repository root, enter the deployment directory:

```bash
cd despliegue
```

Configure a local `.env` file using the deployment variables. If the sanitized `.env.example` is available, copy it to `.env` first.

```bash
cp .env.example .env
```

On PowerShell, use `Copy-Item .env.example .env` instead. Set `DISTANCE_MATRIX_API_KEY` to your own key and configure the database credentials consistently with `docker-compose.yml` and the database health checks. Keep the existing internal service names and URLs unless you also update the Compose configuration.

Build and launch the stack:

```bash
docker compose up --build
```

The multi-stage Dockerfiles compile and package the three Java applications with Maven and run them on Eclipse Temurin 21. No local Java or Maven installation is needed for this deployment method. Keycloak imports the bundled realm configuration, and the business services initialize development data at startup.

To stop the stack:

```bash
docker compose down
```

The current database seeders may fail when initialized against previously seeded data. For a clean **development-only** reset, run:

```bash
docker compose down -v
docker compose up --build
```

**Warning:** `down -v` permanently deletes the stack's database volumes and stored data.

### API access

The gateway exposes the following routes using the default configuration:

| Resource | URL |
| --- | --- |
| Request Service | `http://localhost:8080/api/solicitudes/` |
| Logistics Service | `http://localhost:8080/api/logistica/` |
| Keycloak realm | `http://localhost:8080/auth/realms/bda-realm` |
| Request Service OpenAPI JSON | `http://localhost:8080/api/solicitudes/v3/api-docs` |
| Logistics Service OpenAPI JSON | `http://localhost:8080/api/logistica/v3/api-docs` |

Use a token issued by the `bda-realm` realm with the appropriate role for protected endpoints. The included `frontend-gateway` client is configured for password grants in the local demo environment; use a configured demo account and do not expose its credentials publicly.

```bash
curl http://localhost:8080/api/solicitudes/contenedor/pendientes \
  -H "Authorization: Bearer $ACCESS_TOKEN"
```

This example requires the `ADMIN` or `OPERADOR` role. Both business services include OpenAPI documentation and Swagger UI dependencies. The gateway explicitly routes their documentation paths.

### Selected endpoints

The original Spanish endpoint names are preserved in the implementation.

| Method | Gateway path | Purpose |
| --- | --- | --- |
| POST | `/api/solicitudes/solicitud` | Create a draft request |
| POST | `/api/solicitudes/solicitud/{id}/programar` | Schedule a transport request |
| GET | `/api/solicitudes/contenedor/{id}` | Retrieve container details and status history |
| GET | `/api/solicitudes/contenedor/pendientes` | Filter pending containers |
| GET | `/api/logistica/camiones/disponibles` | List available trucks |
| GET | `/api/logistica/rutas/{id}` | Retrieve a planned route |
| POST | `/api/logistica/asignaciones/{tramoId}/asignar` | Assign a truck and carrier to a route leg |
| POST | `/api/logistica/viajes/{tramoId}/iniciar` | Start a trip |
| POST | `/api/logistica/viajes/{tramoId}/finalizar` | Complete a trip |

## Repository structure

```text
.
├── ApiGateway/                  # Spring Cloud Gateway and security configuration
├── ms-solicitudes/               # Request and container management microservice
├── ms-logistica/                 # Route planning and logistics microservice
│   └── src/test/                 # Cost, mapping API, and route planning tests
└── despliegue/                   # Deployment configuration
    ├── docker-compose.yml
    ├── Dockerfile.gateway
    ├── Dockerfile.ms-solicitudes
    ├── Dockerfile.ms-logistica
    ├── keycloak/                 # Realm import configuration
    └── mysql/                    # Database initialization files
```

The business services separate REST controllers, domain models, DTOs, business services, repositories, security configuration, and external API clients.

## Testing and development notes

The Logistics Service includes test cases for transportation cost calculations, Google Maps response handling, and direct and multi-leg route generation. H2 is available for local testing. Each Java module includes its own Maven wrapper.

```bash
cd ms-logistica
./mvnw test
```

On Windows, use `mvnw.cmd test`. Tests are skipped during Docker image builds in the current configuration. The integration test suite is included as development work and should be validated before relying on it as a regression suite.

This is an academic development environment, not a production-hardened deployment. Before deploying publicly, externalize all credentials, restrict the Google API key, replace demo accounts and client secrets, and configure production-grade identity and database security.

## Project context

Developed as a team capstone project for **Backend de Aplicaciones (Backend Application Development)** at Universidad Tecnológica Nacional — Facultad Regional Córdoba (UTN FRC), Argentina, in 2025.

The project focuses on applying backend engineering principles to a real-world logistics domain: distributed service design, business rule implementation, authentication and authorization, relational persistence, third-party API consumption, and containerized infrastructure.
