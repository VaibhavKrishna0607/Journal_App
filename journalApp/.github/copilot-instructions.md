# Copilot instructions for Journal App (concise)

This file gives quick, actionable guidance to AI coding agents working in this repository.

- Project type: Spring Boot (Java 17) backend using Spring Web, Spring Data MongoDB, Spring Security; frontend static files served from `src/main/resources/static`.
- Run / build: use Maven. Common commands:
  - `mvn clean install` (build)
  - `mvn spring-boot:run` (run app locally)
  - Tests: `mvn test`

Key locations / patterns
- REST API base paths:
  - Journal entries: `src/main/java/com/vaibh/journalApp/controller/JournalEntryController.java` — endpoints under `/api/journal` (GET, POST, PUT, DELETE, search endpoints)
  - Users: `src/main/java/com/vaibh/journalApp/controller/UserController.java` — endpoints under `/api/users`
- Response wrapper: `src/main/java/com/vaibh/journalApp/dto/ApiResponse.java`. All JSON responses use this shape: { success, message, data }.
- Data layer: MongoDB via `JournalEntryRepository` (extends `MongoRepository`). Date fields use `java.time.LocalDateTime`.
- Security: `src/main/java/com/vaibh/journalApp/config/SecurityConfig.java` — currently permits `/api/journal/**`, `/health-check`, and `/actuator/**` (no auth for journal endpoints). Assume endpoints are open unless SecurityConfig is changed.
- Frontend: static SPA inside `src/main/resources/static` (index.html, app.js, styles.css). The UI interacts with `/api/journal` using the ApiResponse wrapper.

Frontend-specific conventions
- The client expects the API to return ApiResponse with `data` containing the payload. Example: `result.data` in `index.html`.
- JournalEntry JSON shape observed in controller/service/entity: fields include `id`, `title`, `content`, `mood`, `weather`, `date`.
- Search endpoints:
  - `/api/journal/search/title?title=...`
  - `/api/journal/search/mood?mood=...`
  - `/api/journal/search/date-range?start=ISO&end=ISO` (use ISO-8601 timestamps)

When editing backend controllers/services
- Preserve `ApiResponse` wrapping for success/error responses.
- Repository methods use `String` id and `LocalDateTime` for date queries.
- Validation: controllers use Jakarta Validation (`@Valid`) for request DTOs — keep validations aligned with `JournalEntryRequest` in `src/main/java/com/vaibh/journalApp/dto/JournalEntryRequest.java`.

Testing and local dev
- Tests exist under `src/test`. Run `mvn test` to execute unit and integration tests.
- The project expects a running MongoDB on localhost:27017 by default (see `README.md` and `application.properties` in resources).

Small, safe changes AI can make without asking
- Add or refactor static frontend (split JS/CSS) inside `src/main/resources/static` — the server serves these as static resources.
- Improve UI or add client-side validation that mirrors server validation.
- Add small helper endpoints in controllers only if tests and existing callers are updated accordingly.

When you need to ask the human
- If you plan to change authentication (e.g., lock `/api/journal`), ask whether frontend should handle login and which auth scheme to use.
- If changing the MongoDB connection or data model, confirm migration/backfill strategies.

Examples in this repo to reference
- Controller patterns: `JournalEntryController.java`
- Service + repo: `JournalEntryService.java` + `JournalEntryRepository.java`
- Security config: `SecurityConfig.java`
- Frontend demo: `src/main/resources/static/index.html`, `app.js`, `styles.css`

Keep the instructions short and reference files above when making code edits.
