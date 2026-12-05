# Mis ahorros backend

Spring Boot (Java 21, Maven) + MariaDB.

## Configuration

Profiles: `local` (local DB, see `application-local.yaml`), `prod` (needs `DB_JDBC_URL`, `DB_USER`, `DB_PASS`).

Required env vars: `MIS_AHORROS_ADMIN_JWT_CLIENT_ID`, `MIS_AHORROS_ADMIN_JWT_CLIENT_SECRET`.

## Run

    SPRING_PROFILES_ACTIVE=local mvn spring-boot:run
