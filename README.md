# Hello World Spring Boot REST API

A minimal Spring Boot application exposing a `GET /hello` REST endpoint, with JUnit 5 tests.

## Requirements

- JDK 17+
- Maven 3.9+ (or use your IDE's built-in Maven support)

## Run

```bash
mvn spring-boot:run
```

Then visit:

- http://localhost:8080/hello → `Hello, World!`
- http://localhost:8080/hello?name=Kishaun → `Hello, Kishaun!`

## Test

```bash
mvn test
```

Includes:
- `HelloControllerTest` — unit test calling the controller method directly
- `HelloControllerWebTest` — `@WebMvcTest` MockMvc test for the `/hello` endpoint
- `HelloWorldApplicationTests` — Spring context load smoke test
