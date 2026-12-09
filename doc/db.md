# MariaDB

To prepare the MariaDB database for Mis Ahorros Backend:

1. Install MariaDB: visit [Download MariaDB Server](https://mariadb.org/download/?t=repo-config), select your Linux distribution and the latest MariaDB version, then follow the instructions.

2. Configure network access: edit `/etc/mysql/mariadb.conf.d/50-server.cnf` and update `bind-address` to allow connections from other systems on the same local network:

    ```cnf
    bind-address = YOUR_SERVER_IP
    ```

3. Create a dedicated database user:

    ```sql
    CREATE USER 'misahorros_admin'@'%' IDENTIFIED BY 'strong_password';
    GRANT ALL PRIVILEGES ON misahorros.* TO 'misahorros_admin'@'%';
    FLUSH PRIVILEGES;
    ```

    The privileges take effect once the database is created.

4. Create the database (and schema) as **root** (or another administrative user), e.g. `CREATE DATABASE misahorros;`.

## Development

MariaDB for development (local environment) can be easily installed with Docker:

```bash
docker run --name mariadb-container -e MARIADB_ROOT_PASSWORD=root -p 3306:3306 mariadb:10.11
```

Then create the `misahorros` database (see [`application-local.yaml`](/src/main/resources/application-local.yaml)) with a database manager such as DBeaver.

## Useful SQL statements

```sql
SHOW DATABASES;
SELECT User, Host FROM mysql.user;
DROP USER 'myuser'@'%';
```

`%` is the host where the user was created: an IP or `%` as wildcard.

