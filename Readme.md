# Shop API

A Spring Boot e-commerce API with product catalog and shopping cart functionality.

## Tech Stack

- Java 21
- Spring Boot 4.0.1
- PostgreSQL
- JPA/Hibernate
- Swagger/OpenAPI
- Maven

## Prerequisites

- Java 21
- Docker (for PostgreSQL)
- Maven (or use included Maven wrapper)

## How to Run

1. **Start PostgreSQL database:**

   ```bash
   docker-compose up -d
   ```

2. **Run the application:**

   ```bash
   ./mvnw spring-boot:run
   ```

3. **Access Swagger UI:**

   ```
   http://localhost:8080/swagger-ui.html
   ```

4. **Access API documentation:**
   ```
   http://localhost:8080/v3/api-docs
   ```

## TODO

- [ ] Add user authentication and authorization
- [ ] Implement order management
- [ ] Implement product reviews and ratings
- [ ] Add image upload functionality(Atleast store it as bits)
- [ ] Implement pagination for product listing
- [ ] Add Redis caching layer (removed for now)[Facing error for Spring boot 4.1.x]
- [ ] Add comprehensive unit and integration tests
- [ ] Add inventory management features
