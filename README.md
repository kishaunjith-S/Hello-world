# Naming Repo

A Spring Boot REST API backed by an H2 in-memory database, which maps short names to full
names, with an Angular frontend ("Naming Repo") for searching and adding mappings. JUnit 5
and Angular/Jasmine tests included.

## Backend (Spring Boot)

### Requirements

- JDK 17+
- Maven 3.9+ (or use your IDE's built-in Maven support)

### Run

```bash
mvn spring-boot:run
```

Runs on http://localhost:8080. Endpoints:

- `GET /hello?name=Kishaun` → `Hello, Kishaunjith Senthiljith!` (legacy greeting endpoint, falls back to the raw name if unmapped)
- `GET /api/names` → `200` with all mappings, ordered by short name
- `GET /api/names/{shortName}` → `200 { "shortName": "...", "fullName": "..." }`, or `404` if not found
- `POST /api/names` with body `{ "shortName": "...", "fullName": "..." }` → `201` with the created mapping, `400` if either field is blank, `409` if the short name already exists
- `DELETE /api/names/{shortName}` → `204` if deleted, `404` if it didn't exist
- http://localhost:8080/h2-console → H2 web console (JDBC URL: `jdbc:h2:mem:hellodb`, user `sa`, blank password)

Seed data lives in [src/main/resources/data.sql](src/main/resources/data.sql); add more
`INSERT` rows there to map additional names.

### Test

```bash
mvn test
```

Includes unit tests (`HelloControllerTest`, `GreetingServiceTest`, `NameMappingServiceTest`),
web-layer MockMvc tests (`HelloControllerWebTest`, `NameControllerWebTest`), a repository test
against real H2 (`NameMappingRepositoryTest`), and a full end-to-end context test
(`HelloWorldApplicationTests`).

## Frontend (Angular)

Lives in [frontend/](frontend). Landing page shows "Welcome to Naming Repo" with three panels:
**Search** (look up a full name by short name), **Add Name** (add a new short name → full
name mapping, which refreshes the list below on success), and **All Names** (a table of every
mapping with a Delete button per row). Talks to the backend at `http://localhost:8080/api/names`;
the backend's `WebConfig` allows CORS from `http://localhost:4200`.

### Run

```bash
cd frontend
npm install
npx ng serve
```

Open http://localhost:4200 — the backend must be running separately on port 8080.

### Test

```bash
cd frontend
npx ng test --watch=false --browsers=ChromeHeadless
```
