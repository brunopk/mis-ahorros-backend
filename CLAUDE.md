# CLAUDE.md

Java 21 + Maven, Spring Boot. MariaDB required (see [`doc/db.md`](/doc/db.md)).

## Commands

- Run locally: `SPRING_PROFILES_ACTIVE=local MIS_AHORROS_ADMIN_JWT_CLIENT_ID=x MIS_AHORROS_ADMIN_JWT_CLIENT_SECRET=y mvn spring-boot:run`
  - Do NOT define `DB_JDBC_URL`, `DB_USER` or `DB_PASS` locally
  - [`application-local.yaml`](/src/main/resources/application-local.yaml) already sets them
- Build: `mvn package`
- Lint: `mvn checkstyle:check` (config in [`checkstyle.xml`](/checkstyle.xml))
- Tests: `mvn test` / `mvn test -Dtest=ClassName#method`

Configuration (Spring profiles, required env vars): see [`doc/configuration.md`](/doc/configuration.md)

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

### Security

- Config: `config/SecurityConfig`
- Stateless JWT. Tokens from `POST /oauth2/token` (client credentials), validated as resource server
- Details: [`doc/security.md`](/doc/security.md#client-credentials-flow)

## Code conventions

### Domain terms

- Use the terms in [`doc/glossary.md`](/doc/glossary.md) in specs, code and docs

### Services and repositories

- Each service is an interface (`FooService`) plus an implementation (`FooServiceImpl`)
- Repositories are Spring Data JPA interfaces, one per entity

### DTOs

- Entities are never exposed by the API; each maps to a DTO (`dto` package, `*Dto` records):
  - Attributes may differ from the entity
  - DTOs hold the validation annotations and the snake_case JSON names (`@JsonProperty("category_id")`)
  - Mapping lives in a mapper class in `utils`, called from the services

### Error handling

- Errors are reported by throwing `ApiException` (a `RuntimeException` with an `HttpStatus` and an `ErrorCode`). `CustomExceptionHandler` (`@ControllerAdvice`) turns every exception into an `ErrorDto`:
  - Custom exceptions (`exceptions` package):
    - `ApiException`: base class. Used directly for most errors
    - `ResourceNotFoundException(Class<?>)`: 404 with `RESOURCE_NOT_FOUND`
  - Framework exceptions (e.g. bean validation, unreadable body) are handled there as `BAD_REQUEST`
  - Any other exception becomes a generic `INTERNAL_SERVER_ERROR`
  - New error types go in the `ErrorCode` enum

### Commit messages

- When generating a commit message for an OpenSpec change, use the exact name of the change
  - The name is the folder name in [`openspec/changes/`](/openspec/changes/)

### Maven

Conventions in [`pom.xml`](/pom.xml):

- Declare every dependency twice:
  - In `dependencies`, without `<version>`
  - In `dependencyManagement`, with the version
  - Exception: test dependencies (e.g. `spring-boot-starter-test`) only go in `dependencies`
- Group dependencies with a comment, in the same order in both blocks:
  - `<!-- Spring -->`
  - `<!-- Database -->`
  - `<!-- Other -->`
- Versions:
  - Spring Boot starters use the `${spring-boot-starter.version}` property
  - Any other dependency has its version inline in `dependencyManagement`
- Checkstyle (`maven-checkstyle-plugin`) runs the `check` goal in the `verify` phase and fails on errors

### Markdown

- Reference files and folders as a link whose text is the path in code format, e.g. [`doc/db.md`](/doc/db.md)
- Reference a section of a file as `refer to the [Section name](/path/file.md#anchor) section in [`path/file.md`](/path/file.md)`
  - Example: `Refer to the [Environment variables](/doc/configuration.md#environment-variables) section in [`/doc/configuration.md`](/doc/configuration.md).`
  - Use the exact heading text as the link text
  - Applies to all Markdown files
- List every new file in `doc/` in the "Additional information" section of [`README.md`](/README.md)
  - Format: `Refer to [`/doc/file.md`](/doc/file.md) for more information about <generic topic>`
  - Keep the topic generic and give an example, e.g. `... about Linux configuration, such as the `systemd` service unit file`
- Keep sentences short, one idea each
  - Split long sentences into sub-bullets, e.g. one per rule, outcome or example
  - Applies to docs and OpenSpec artifacts (`openspec/changes/*`)
