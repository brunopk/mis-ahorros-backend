# Mis Ahorros Backend

## Requirements

- [MariaDB](/doc/db.md)
- Java 21 JRE
- Maven

> Maven and the JRE can be installed with [SdkMan!](https://sdkman.io/).
>
> The JRE can also be installed with the APT package manager.

## Installation

1. Generate the JAR file with Maven:
      ```bash
      mvn package
      ```
2. Create the `/root/mis-ahorros-backend.env` file for environment variables. Refer to [`/doc/configuration.md`](/doc/configuration.md#environment-variables).

> By default, the JAR file is generated in the `target/` folder.

## Configuration

Configuration is split across Spring property files, with environment variables required at startup.

Refer to [`/doc/configuration.md`](/doc/configuration.md) for the property files and the table of environment variables.

## Development

### Requirements

- [MariaDB](/doc/db.md)
- Java 21 JRE
- Maven

### Configuration

For **development**, the configuration file is [`application-local.yaml`](/src/main/resources/application-local.yaml).

> For local development, `DB_JDBC_URL`, `DB_USER`, and `DB_PASS` **must not** be defined, since these values are already specified in `application-local.yaml`.

### Running Mis Ahorros Backend

To start the server:

```bash
SPRING_PROFILES_ACTIVE=local MIS_AHORROS_ADMIN_JWT_CLIENT_ID=x MIS_AHORROS_ADMIN_JWT_CLIENT_SECRET=y mvn spring-boot:run
```

To use Checkstyle for linting:

```bash
mvn checkstyle:check
```

For more development tips, follow [`/doc/development.md`](/doc/development.md).

### OpenSpec

This project uses [OpenSpec](https://github.com/Fission-AI/OpenSpec/) for development, for more information refer to the [OpenSpec](/doc/development.md#openspec) section in [`/doc/development.md`](/doc/development.md).

For a comprehensive development guide including architecture, commands, testing, and linting, see [`CLAUDE.md`](CLAUDE.md).

## Additional information

- Refer to [`/doc/configuration.md`](/doc/configuration.md) for more information about property files and environment variables.
- Refer to [`/doc/security.md`](/doc/security.md) for more information about the authentication flow used by Mis Ahorros Backend.
- Refer to [`/doc/db.md`](/doc/db.md) for MariaDB setup.
- Refer to [`/doc/spring.md`](/doc/spring.md) for Spring tips (logging, OAuth2).
- Refer to [`/doc/development.md`](/doc/development.md) for more development related information (OpenSpec, properties, etc.)
- Refer to [`/doc/glossary.md`](/doc/glossary.md) for more information about the domain terms, such as place, operation and fixed-term deposit.

## Links

- [SdkMan!](https://sdkman.io/)
- [Fission-AI/OpenSpec/](https://github.com/Fission-AI/OpenSpec/)
