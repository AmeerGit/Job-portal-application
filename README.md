# Job Portal Application

A job portal application with a React frontend and a layered Spring Boot REST API.
The backend uses Java 21, Spring Boot, Spring Web, Spring Data JPA, and MySQL.

The codebase follows a practical separation of responsibilities:

```text
Controller  ->  Service  ->  Repository  ->  MySQL
```

That structure keeps HTTP concerns, business logic, and persistence concerns independent,
making the application easier to test, extend, and maintain as new job-portal features are
introduced.

## Current functionality

- Exposes a REST endpoint for retrieving companies.
- Persists company records in MySQL through Spring Data JPA.
- Automatically maps the `Company` entity to a relational database table.
- Includes the React/Vite UI in `job-portal-ui/`.
- Uses constructor-based dependency injection.
- Uses Maven for reproducible builds and dependency management.

## API

### Get all companies

```http
GET /api/companies
```

Example request:

```bash
curl http://localhost:8080/api/companies
```

Example response:

```json
[
  {
    "id": 1,
    "name": "Google",
    "description": "Technology company"
  }
]
```

## Technology stack

- Java 21
- Spring Boot 4
- Spring Web
- Spring Data JPA / Hibernate
- MySQL
- Maven

## Project structure

```text
src/main/java/com/easybytes/section7/
├── controller/   # REST API endpoints
├── config/        # Web configuration, including CORS
├── entity/       # JPA persistence models
├── repository/   # Database access through Spring Data
├── service/      # Application and business logic
└── JobPortalApplication.java
job-portal-ui/    # React/Vite frontend
```

## Run locally

### Prerequisites

- Java 21+
- Maven 3.9+
- MySQL 8+
- Node.js 20+ and npm

Create the database before starting the application:

```sql
CREATE DATABASE jobapplicationdb;
```

The current local configuration expects:

```text
Host: localhost
Port: 3306
Database: jobapplicationdb
Username: root
Password: root
```

Start the application:

```bash
mvn spring-boot:run
```

The API is available at:

```text
http://localhost:8080
```

You can also build the project with:

```bash
mvn clean package
```

### Start the UI

In a separate terminal, install the frontend dependencies and start Vite:

```bash
cd job-portal-ui
npm install
npm run dev
```

Open the UI at `http://localhost:5173`. It calls the backend at
`http://localhost:8080/api`; the backend CORS configuration allows this local UI origin.

## Database configuration

Database settings are stored in `src/main/resources/application.properties`.
For production deployments, credentials should be supplied through environment variables
or a secrets manager rather than committed to source control.

## Roadmap

- Add company create, update, and delete endpoints.
- Add job and application entities with relationships.
- Add request validation and consistent error handling.
- Add unit and integration test coverage.
- Add API documentation with OpenAPI/Swagger.
- Add Docker Compose and CI/CD automation.

## Why this project

This repository is a focused example of backend engineering fundamentals: clear layering,
dependency injection, ORM-based persistence, RESTful API design, and an incremental path
toward production readiness. It is intentionally structured so additional domain features
can be added without tightly coupling the web, service, and database layers.
