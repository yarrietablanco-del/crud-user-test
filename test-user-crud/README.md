# User CRUD API

This project is a user management CRUD using Java 17, Spring Boot, hexagonal architecture, with basic authentication, Swagger, in-memory H2, and unit testing with Mockito and Jacoco.

## Features
- Hexagonal architecture
- CRUD endpoints: create, retrieve, update, delete users
- In-memory H2 database
- Swagger (OpenAPI) documentation
- Unit testing (Mockito)
- Coverage (Jacoco)

## Run the application

```bash
./mvnw spring-boot:run
```

## Swagger UI Access

- [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## Main Endpoints

- `POST /api/users` - Create user
- `GET /api/users/{id}` - Get user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user
- `GET /api/users` - List users

## H2 Console Access

- [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

## Testing and Coverage

```bash
./mvnw test
./mvnw jacoco:report
```

## Notes
- Authentication for each endpoint is via basic auth.

## Technical Debt

- **Authentication Best Practices:**
  - For production, consider OAuth2/OIDC (e.g., Keycloak, Auth0) or JWT with a secure provider. HTTP Basic is only for demos or internal tools.
- **Password Handling:**
  - User passwords should always be hashed and salted (e.g., BCrypt, Argon2). Never store plain text passwords. This demo uses plain text for simplicity.
- **User Roles & Permissions:**
  - No role-based access control (RBAC) implemented. In real-world apps, restrict actions by user roles.
- **Validation & Error Handling:**
  - Input validation and detailed error responses are minimal. Add validation for all user input and handle errors gracefully.
- **Testing:**
  - Only basic unit tests are provided. Add integration and security tests for robustness.
- **Environment Variables:**
  - Sensitive config (e.g., DB credentials, secrets) should be externalized, not hardcoded in properties files.
- **API Security:**
  - Add rate limiting, logging, and monitoring in production deployments.
