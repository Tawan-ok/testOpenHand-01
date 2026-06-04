# Hello World API — Java Spring Boot

## Requirements

Build a simple REST API using Java Spring Boot that returns a "Hello, World!" message.

---

## Functional Requirements

- `GET /hello` — returns `{ "message": "Hello, World!" }` with HTTP 200
- `GET /hello?name=John` — returns `{ "message": "Hello, John!" }` with HTTP 200

## Technical Requirements

- Java 17+
- Spring Boot 3.x
- Maven or Gradle as build tool
- Runs on port `8080` by default

## Project Structure

```
src/
└── main/
    └── java/
        └── com/example/hello/
            ├── HelloApplication.java
            └── HelloController.java
```

## Expected Response Format

```json
{
  "message": "Hello, World!"
}
```

## How to Run

```bash
./mvnw spring-boot:run
```

Then call the API:

```bash
curl http://localhost:8080/hello
curl http://localhost:8080/hello?name=John
```
