# Hello World Spring Boot REST API

A Spring Boot application exposing a `GET /hello` REST endpoint backed by an H2 in-memory
database, which maps short names to full names. JUnit 5 tests included.

## Requirements

- JDK 17+
- Maven 3.9+ (or use your IDE's built-in Maven support)

## Run

```bash
mvn spring-boot:run
```

Then visit:

- http://localhost:8080/hello → `Hello, World!` (no mapping, falls back to the raw name)
- http://localhost:8080/hello?name=Kishaun → `Hello, Kishaunjith Senthiljith!` (resolved from the H2 `name_mapping` table)
- http://localhost:8080/h2-console → H2 web console (JDBC URL: `jdbc:h2:mem:hellodb`, user `sa`, blank password)

Seed data lives in [src/main/resources/data.sql](src/main/resources/data.sql); add more
`INSERT` rows there to map additional names.

## Test

```bash
mvn test
```

Includes:
- `HelloControllerTest` — unit test calling the controller method directly, with `GreetingService` mocked
- `GreetingServiceTest` — unit test for the name-resolution logic, with the repository mocked
- `NameMappingRepositoryTest` — `@DataJpaTest` verifying the repository against the real H2 schema + seeded data
- `HelloControllerWebTest` — `@WebMvcTest` MockMvc test for the `/hello` endpoint, with `GreetingService` mocked
- `HelloWorldApplicationTests` — full Spring context load, plus an end-to-end HTTP test against the real H2 database
