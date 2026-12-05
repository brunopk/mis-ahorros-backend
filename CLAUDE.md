# CLAUDE.md

Java 21 + Maven, Spring Boot. MariaDB required.

## Commands

- Run locally: `SPRING_PROFILES_ACTIVE=local MIS_AHORROS_ADMIN_JWT_CLIENT_ID=x MIS_AHORROS_ADMIN_JWT_CLIENT_SECRET=y mvn spring-boot:run`
- Build: `mvn package`
- Lint: `mvn checkstyle:check`
- Tests: `mvn test` / `mvn test -Dtest=ClassName#method`

## Architecture

Package root: `com.bruno.misahorros`. Flow: `controllers` → `services` → `repositories` → `entities`.

- `controllers`: REST endpoints (`MainController` has `GET /ping` as the sample)
- `services`: interface + `*Impl`
- `repositories`: Spring Data JPA, one per entity
- `entities`: JPA entities
- `dto`: request/response records
- `config`: security, web MVC
- `exceptions`, `enums`, `utils`: `ApiException`, `ErrorCode`, `ErrorMessages`
- `CustomExceptionHandler`: maps exceptions to `ErrorDto`

Security: stateless JWT. Tokens from `POST /oauth2/token` (client credentials), validated as resource server.
