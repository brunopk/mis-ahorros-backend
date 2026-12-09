# Configuration

Configuration is split across three property files:

- [`application.yaml`](/src/main/resources/application.yaml): base configuration
- [`application-local.yaml`](/src/main/resources/application-local.yaml): overrides for the **local** environment
- [`application-prod.yaml`](/src/main/resources/application-prod.yaml): overrides for the **production** environment

Environment-specific properties are overridden through Spring profiles.

## Environment variables

Some properties reference **environment variables**. They must be defined before starting the application.

| Variable                              | Description                                                                                                                                                                                                               |
|---------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `DB_JDBC_URL`                         | MariaDB JDBC URL. Must follow: `jdbc:mariadb://<HOSTNAME>:3306/<DATABASE>?serverTimezone=UTC`. For local development, this variable **must not** be defined because it is already configured in `application-local.yaml`. |
| `DB_USER`                             | MariaDB username. Should use a **new dedicated** MariaDB user. Refer to [`/doc/db.md`](/doc/db.md). For local development, this variable **must not** be defined.                                                         |
| `DB_PASS`                             | MariaDB password for `DB_USER`. For local development, this variable **must not** be defined.                                                                                                                             |
| `MIS_AHORROS_ADMIN_JWT_CLIENT_ID`     | Client ID for the *admin* user. Uses the [Client Credentials flow](/doc/security.md#client-credentials-flow).                                                                                                             |
| `MIS_AHORROS_ADMIN_JWT_CLIENT_SECRET` | Client secret associated with `MIS_AHORROS_ADMIN_JWT_CLIENT_ID`. Uses the [Client Credentials flow](/doc/security.md#client-credentials-flow).                                                                            |

In production, it is recommended to define the variables in `/root/mis-ahorros-backend.env`:

```dotenv
SPRING_PROFILES_ACTIVE=prod
DB_JDBC_URL=jdbc:mariadb://<HOSTNAME>:3306/<DATABASE>?serverTimezone=UTC
DB_USER=root
DB_PASS=root
MIS_AHORROS_ADMIN_JWT_CLIENT_ID=admin
MIS_AHORROS_ADMIN_JWT_CLIENT_SECRET=admin
```

Replace each variable with the corresponding value.
