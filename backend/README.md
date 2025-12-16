# Client Migration Tool - Backend

### Overview
This is the backend service for the Client Migration Tool, developed using **Spring Boot**.  
It allows migrating clients from a legacy system to a new system using an in-memory data store.

**Key Features:**
- List legacy clients
- Migrate a client by ID
- List migrated clients
- Prevent duplicate migrations
- Logging for successful migrations
- RESTful API design
- Swagger UI for API documentation and testing

---

### Technologies Used
- Java 17 (or your preferred version)
- Spring Boot 3+
- Spring Web
- SLF4J (logging)
- Springdoc OpenAPI (Swagger UI)

---

## Getting Started

### Prerequisites
- Java 17+
- Maven

### Run the Backend
```bash

# Unzip the project archive
unzip backend.zip
cd backend

# Build and run
./mvnw spring-boot:run
```

#### Or Run from Your IDE
- Open the project in IntelliJ IDEA or Eclipse.
- Navigate to `src/main/java/com/example/migration/MigrationApplication.java`.
- Right-click the file and select `Run 'MigrationApplication.main()'`.

---

### Project Structure & Codebase Handling
- **Main Class:** `MigrationApplication.java` is the entry point.
- **Controllers:** Handle HTTP requests (see `controller/ClientMigrationController.java`).
- **Service Layer:** Business logic for migration is in `service/impl/ClientServiceImpl.java`.
- **DTOs:** Data transfer objects for API responses.
- **Exception Handling:**
  - Custom exceptions: `ClientNotFoundException`, `ClientAlreadyMigratedException`.
  - All exceptions are handled globally by `GlobalExceptionHandler.java` to provide clear error responses.
- **API Documentation:** Swagger UI is available at `/swagger-ui.html` when the app is running.

---

### How to Check and Test the Codebase
- **Unit Tests:**
  - Run all tests with:
    ```bash
    ./mvnw test
    ```
  - Main test class: `src/test/java/com/example/migration/MigrationApplicationTests.java`
- **Manual Testing:**
  - Use Swagger UI or the Postman collection located in the root folder (see `postman-collection.json`) to test endpoints.
- **Error Handling:**
  - Try migrating a non-existent or already-migrated client to see error responses.

---

### API Endpoints
- `GET /api/legacy/clients` — List legacy clients.
- `GET /api/new/clients` — List migrated clients.
- `POST /api/migrate/{id}` — Migrate a client by ID.

---

### Notes
- The application uses in-memory storage; data resets on restart.
- For further details, see the source code and comments.

© 2025 Client Migration Tool
By: Gutu Daniel 