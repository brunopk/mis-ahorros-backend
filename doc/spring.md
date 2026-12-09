# Spring

## Logging

- To debug security issues it may be useful to enable *trace* or *debug* level for specific packages in Spring properties:
   ```yaml
   logging:
      level:
         org.springframework.security: trace
         springframework.web.client: trace
   ```
- The same idea can be used to change the logging level for any package: `logging.level.<PACKAGE-NAME>: <LEVEL>`

## OAuth2

- When using Spring Authorization Server with Nimbus JOSE+JWT (via *spring-security-oauth2-jose*, a transitive dependency of *spring-boot-starter-oauth2-authorization-server*), a default in-memory RSA key may be autoconfigured to sign JWTs (RS256) if no explicit `JWKSource` is defined. This is sufficient for simple setups, but **it should be replaced with a persistent key configuration for scalable or distributed environments**.

## Database

Database configuration is defined in `spring.datasource` in the corresponding properties file.
