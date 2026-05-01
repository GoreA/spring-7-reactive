# Spring Reactive Beer API

A reactive Spring Boot sample application that exposes CRUD endpoints for managing beers. The project uses Spring WebFlux, Spring Data R2DBC, H2, MapStruct, and JWT-based resource server security.

## Features

- Reactive REST API with `Mono` and `Flux`
- CRUD operations for beers
- Filtering beers by style
- R2DBC persistence with H2
- Database schema initialization on startup
- Seed data loaded at application startup
- DTO/entity mapping with MapStruct
- JWT resource server configuration with Spring Security

## Tech Stack

- Java 25
- Spring Boot 4.0.5
- Spring WebFlux
- Spring Data R2DBC
- H2 Database
- Spring Security OAuth2 Resource Server
- MapStruct
- Lombok
- Maven

## Project Structure

```text
src/main/java/guru/spring/springreactive
├── SpringReactiveApplication.java
├── bootstrap/
│   └── BootStrapData.java
├── config/
│   ├── DatabaseConfig.java
│   └── SecurityConfig.java
├── controllers/
│   └── BeerController.java
├── domain/
│   └── Beer.java
├── mappers/
│   └── BeerMapper.java
├── model/
│   └── BeerDTO.java
├── repositories/
│   └── BeerRepository.java
└── services/
    ├── BeerService.java
    └── BeerServiceImpl.java
```

## Running the Application

### Prerequisites

- Java 25
- Maven Wrapper included in the repository
- An OAuth2/JWT issuer available at `http://localhost:8081` if security remains enabled as currently configured

### Start the app

```bash
./mvnw spring-boot:run
```

The application is configured to run on port `8083`.

## API Overview

Base path:

- `/api/v2/beer`

### Endpoints

#### List all beers

```http
GET /api/v2/beer
```

#### Get beer by ID

```http
GET /api/v2/beer/{beerId}
```

#### Filter by style

```http
GET /api/v2/beer?style=IPA
```

#### Create a beer

```http
POST /api/v2/beer
Content-Type: application/json
```

Example body:

```json
{
  "beerName": "Space Dust",
  "beerStyle": "IPA",
  "upc": "123213",
  "quantityOnHand": 12,
  "price": 10
}
```

#### Update a beer

```http
PUT /api/v2/beer/{beerId}
Content-Type: application/json
```

#### Delete a beer

```http
DELETE /api/v2/beer/{beerId}
```

## Quick Examples

```bash
curl http://localhost:8083/api/v2/beer
```

```bash
curl http://localhost:8083/api/v2/beer/1
```

```bash
curl "http://localhost:8083/api/v2/beer?style=IPA"
```

```bash
curl -X POST http://localhost:8083/api/v2/beer \
  -H "Content-Type: application/json" \
  -d '{
    "beerName": "Space Dust",
    "beerStyle": "IPA",
    "upc": "123213",
    "quantityOnHand": 12,
    "price": 10
  }'
```

## Domain Model

### `Beer`

Persistent entity fields:

- `id`
- `beerName`
- `beerStyle`
- `upc`
- `quantityOnHand`
- `price`
- `createdDate`
- `lastModifiedDate`

### `BeerDTO`

API DTO with validation constraints. Current validations include:

- `beerName`: required, 3..255 characters
- `beerStyle`: 3..255 characters
- `upc`: 3..55 characters
- `quantityOnHand`: required

## Database

The schema is initialized from:

- `src/main/resources/schema.sql`

R2DBC initialization is configured in:

- `src/main/java/guru/spring/springreactive/config/DatabaseConfig.java`

Sample data is loaded on startup by:

- `src/main/java/guru/spring/springreactive/bootstrap/BootStrapData.java`

Seeded records currently include:

- `Galaxy Cat`
- `Crank`
- `Sunshine City`

## Security

Security is configured in:

- `src/main/java/guru/spring/springreactive/config/SecurityConfig.java`

Current behavior:

- Swagger/OpenAPI-related paths are permitted
- all other exchanges require authentication
- JWT validation is configured using `issuer-uri` and `jwk-set-uri`

Current application settings:

```yaml
server:
  port: 8083

spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: "http://localhost:8081"
          jwk-set-uri: "http://localhost:8081/.well-known/jwks.json"
```

## Testing

Run all tests with:

```bash
./mvnw test
```

Current test classes:

- `SpringReactiveApplicationTests`
- `BeerControllerTest`
- `BeerRepositoryTest`

## Notes and Caveats

- `BeerController` currently builds the `Location` header using a hardcoded base URL of `http://localhost:8080`, while the app is configured to run on port `8083`.
- The `PUT` and `DELETE` endpoints currently call `.subscribe()` inside the controller, which is not the usual reactive pattern.
- Since this is a WebFlux application, Swagger/OpenAPI dependencies should match WebFlux rather than MVC.

## Useful Files

- `pom.xml`
- `src/main/resources/application.yml`
- `src/main/java/guru/spring/springreactive/controllers/BeerController.java`
- `src/main/java/guru/spring/springreactive/services/BeerServiceImpl.java`
- `src/main/java/guru/spring/springreactive/config/SecurityConfig.java`

## License

Add your preferred license information here.

