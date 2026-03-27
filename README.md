# Shrine Tours 10 API Enterprise Demo

This package is an enterprise-style Spring Boot demo backend prepared for client presentation.

## Included endpoints
- POST `/api/v1/auth/login`
- POST `/api/v1/auth/register`
- POST `/api/v1/auth/google`
- POST `/api/v1/auth/logout`
- GET `/api/v1/trips`
- GET `/api/v1/trips/{id}`
- POST `/api/v1/trips`
- POST `/api/v1/trips/generate`
- GET `/api/v1/itineraries/{id}`
- GET `/api/v1/places?city=Bhopal`
- GET `/api/v1/profile`

## Enterprise improvements
- Thin controllers with request/response responsibility only
- Service + service impl separation
- Validation handling
- Global exception handling
- Structured API response with timestamp and path
- Logging in service layer
- BigQuery analytics stub kept optional

## Run
```bash
mvn clean install
mvn spring-boot:run
```

Swagger:
- `/swagger-ui.html`

H2 console:
- `/h2-console`

Demo login:
- email: `demo@shrinetours.com`
- password: `password123`

## BigQuery
BigQuery is optional and disabled by default in `application.yml`.
Enable it only after setting valid credentials and project values.
