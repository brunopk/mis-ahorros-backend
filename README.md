# Mis ahorros backend

Spring Boot (Java 21, Maven) + MariaDB.

## Configuration

Profiles: `local` (local DB, see `application-local.yaml`), `prod` (needs `DB_JDBC_URL`, `DB_USER`, `DB_PASS`).

Required env vars: `MIS_AHORROS_ADMIN_JWT_CLIENT_ID`, `MIS_AHORROS_ADMIN_JWT_CLIENT_SECRET`.

## Run

    SPRING_PROFILES_ACTIVE=local mvn spring-boot:run

## Development


This project uses [OpenSpec](https://github.com/Fission-AI/OpenSpec/) for development, for more information refer to the [OpenSpec](/doc/development.md#openspec) section in [`/doc/development.md`](/doc/development.md).

For a comprehensive development guide including architecture, commands, testing, and linting, see [`CLAUDE.md`](CLAUDE.md).

## Additional information

Refer to [`/doc/development.md`](/doc/development.md) for more development related information (OpenSpec, properties, etc.)

## Links

[Fission-AI/OpenSpec/](https://github.com/Fission-AI/OpenSpec/)