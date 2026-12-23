# Job Portal Application

A full-stack job portal built with a React frontend and a Java/Spring Boot backend. The project demonstrates a layered REST API, relational persistence with MySQL and Hibernate, and a responsive user interface integrated with the company directory endpoint.

## Application overview

The application is organized as a small full-stack system:

```text
React UI (Vite)
      │ HTTP / JSON
      ▼
Spring Web REST controller
      │
      ▼
Service layer
      │
      ▼
Spring Data JPA / Hibernate
      │
      ▼
MySQL
```

The backend keeps HTTP handling, application logic, and data access in separate layers. Company data is mapped from the JPA entity to a response DTO before it is returned by the API.

## User interface

The React application is in [`job-portal-ui/`](./job-portal-ui/). It provides a responsive job-portal experience with:

- Company directory, search and filters, and company detail pages.
- Job browsing and job detail pages.
- Sign-in, registration, profile, saved-job, and applied-job screens.
- Employer and administration workflows, including job and company management screens.
- Shared navigation, client-side route guards, theme support, and reusable UI components. Route guards improve the interface experience; authorization must be enforced by the backend.

The company directory loads its data from the backend. The backend currently implements `GET /api/companies`; the other screens and workflows require their corresponding backend endpoints to be implemented before they can operate end to end.

## Technology stack

### Backend

- **Java 21**
- **Spring Boot 4**
- **Spring Web** for REST endpoints
- **Spring Data JPA** and **Hibernate ORM** for persistence
- **MySQL** for relational storage
- **Maven** for dependency management and builds
- **Spring Boot Test** for backend test support

### Frontend

- **React 19** and **JavaScript (ES modules)**
- **Vite 7** for development and production builds
- **React Router** for client-side routing
- **Tailwind CSS 4** for styling
- **Axios** for HTTP communication
- **React Context** for shared authentication, company, job, and theme state
- **ESLint** for static analysis

## Backend API

### Retrieve companies

```http
GET /api/companies
Accept: application/vnd.eazyapp+json;v=1.0
```

Example:

```bash
curl -H 'Accept: application/vnd.eazyapp+json;v=1.0' \
  http://localhost:8080/api/companies
```

The endpoint returns company records as JSON. The frontend maps the response into the view model used by the company directory.

## Project structure

```text
.
├── src/main/java/com/easybytes/section7/
│   ├── config/       # Web and CORS configuration
│   ├── controller/   # REST API transport layer
│   ├── dto/          # API response models
│   ├── entity/       # JPA persistence models
│   ├── repository/   # Spring Data repositories
│   ├── service/      # Application logic
│   └── JobPortalApplication.java
├── src/main/resources/
│   └── application.properties
└── job-portal-ui/
    ├── src/
    │   ├── components/
    │   ├── config/
    │   ├── context/
    │   ├── contexts/
    │   ├── pages/
    │   └── services/
    ├── package.json
    └── vite.config.js
```

## Run locally

### Prerequisites

- Java 21 or later
- Maven 3.9 or later
- MySQL 8 or later
- Node.js 20 or later and npm

Create the database:

```sql
CREATE DATABASE jobapplicationdb;
```

Configure the database connection in `src/main/resources/application.properties` for your local MySQL instance. Do not use local development credentials in a deployed environment.

### Start the backend

From the repository root:

```bash
mvn spring-boot:run
```

The backend listens at `http://localhost:8080`.

### Start the frontend

In a second terminal:

```bash
cd job-portal-ui
npm install
npm run dev
```

Open `http://localhost:5173`. The backend CORS configuration allows this local development origin.

### Build and test

Backend:

```bash
mvn test
mvn package
```

Frontend:

```bash
cd job-portal-ui
npm run build
npm run lint
```

## Engineering roadmap

The current implementation is intentionally incremental. Potential next steps include:

- Add validation, consistent API error responses, and tests for controller, service, and persistence behavior.
- Expand the domain model and REST API for jobs, applications, and user workflows.
- Add authentication and authorization enforced by the backend.
- Externalize database configuration and apply schema migrations.
- Add API documentation and a repeatable local environment with containers.
- Add CI checks for backend tests and frontend lint/build.
