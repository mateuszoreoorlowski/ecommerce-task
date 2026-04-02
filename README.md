 Product Catalog API

REST API for product catalog management built with Java 21, Spring Boot, Liquibase and H2.

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Data JPA
- Liquibase
- H2 Database
- Maven

## How to Run

### Requirements

Make sure the following tools are installed:

- JDK 21
- Maven 3.9+

You can verify them with:

```bash
java -version
mvn -version
```

## How to start application

Clone the repository and run:

```bash
git clone <REPOSITORY_URL>
cd <PROJECT_DIRECTORY>
mvn clean spring-boot:run
```

or download ZIP archive

The application will start at:

```bash
http://localhost:8080
```

## Database

The application uses an in-memory H2 database.

Database schema and sample data are created automatically on startup by Liquibase.

### H2 Console

H2 console is available at:

```bash
http://localhost:8080/h2-console
```

Use the following settings:

- JDBC URL: jdbc:h2:mem:catalogdb
- Username: ecommerce
- Password: ecommerce

## API Endpoints

### Products

- GET /products

- GET /products/{id}

- POST /products

- PUT /products/{id}

- DELETE /products/{id}

### Producers

- GET /producers

### Notes

The database is in-memory, so data is reset after application shutdown.

Liquibase runs automatically on startup.

Sample data is loaded automatically.

Authentication and authorization are not included, as they are outside the scope of the task.

## Optional

If Swagger/OpenAPI is enabled in the project, the API documentation is available at:

```bash
http://localhost:8080/swagger-ui/index.html
```
