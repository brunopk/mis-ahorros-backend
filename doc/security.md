# Security

Mis Ahorros Backend is stateless and uses the OAuth 2.0 **Client Credentials flow** for server-to-server authorization. It issues JWT access tokens (`POST /oauth2/token`) and validates them as a resource server.

## Client Credentials flow

1. Obtain a JWT access token by sending a POST request to `http://localhost:8080/oauth2/token` as defined by the OAuth2 Client Credentials standard:
    - Headers:
      - Content-Type: `application/x-www-form-urlencoded`
      - Authorization: `Basic ` followed by `client_id:client_secret` encoded as Base64.
    - Body parameters:
      - grant_type: `client_credentials`
2. Send the obtained access token in the `Authorization` header when invoking an endpoint:
    ```HTTP
    Authorization: Bearer <access_token>
    ```

## Additional information

- The client ID and client secret are configured through the `MIS_AHORROS_ADMIN_JWT_CLIENT_ID` and `MIS_AHORROS_ADMIN_JWT_CLIENT_SECRET` environment variables, respectively.
- Token lifetime is set in `mis-ahorros.security.jwt.ttl-in-hours` (see [`application.yaml`](/src/main/resources/application.yaml)).
- Enabling `trace` logging level for `org.springframework.security` and `springframework.web.client` packages may be useful to troubleshoot security issues. See the [Logging](/doc/spring.md#logging) section in [`/doc/spring.md`](/doc/spring.md).
