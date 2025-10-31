# DataBridge REST API

A RESTful Web API built with Spring Boot for managing clients, integrations, and support tickets for DataBridge Systems.

## Overview

This project simulates a Systems Integration Developer application at DataBridge Systems - a platform connecting distributors and contractors through secure EDI/API integrations and eCommerce workflows. The application provides RESTful endpoints to manage three core entities: Clients, Integrations, and Support Tickets.

## Technologies Used

- **Java 21**
- **Spring Boot 3.2.0**
- **Maven** - Dependency Management
- **Spring Data JPA** - Data Access Layer
- **Hibernate** - ORM
- **MySQL** - Database
- **Lombok** - Boilerplate Reduction (Optional)
- **SLF4J** - Logging
- **Jakarta Validation** - Input Validation

## Features

- Full CRUD operations for all entities
- One-to-Many relationship: Client → Integration
- Many-to-Many relationship: Integration ↔ SupportTicket
- JSON request/response format
- Input validation with proper error messages
- Global exception handling
- Comprehensive logging
- RESTful API design

## Project Structure

```
databridge-rest-api/
├── src/
│   ├── main/
│   │   ├── java/com/databridge/databridgerestapi/
│   │   │   ├── controller/      # REST Controllers
│   │   │   ├── service/         # Business Logic Layer
│   │   │   ├── repository/      # Data Access Layer (JPA Repositories)
│   │   │   ├── entity/          # JPA Entities
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   └── errorhandling/   # Exception Handlers
│   │   └── resources/
│   │       └── application.yml  # Configuration
│   └── test/
├── sample-json/                 # Sample JSON test payloads
├── pom.xml                      # Maven configuration
└── README.md                    # This file
```

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- MySQL 8.0+ (running on localhost:3306)
- IDE (VS Code/Cursor with Java extensions or IntelliJ IDEA)

## Database Setup

1. Create a MySQL database:

```sql
CREATE DATABASE databridge_db;
```

2. Update `src/main/resources/application.yml` with your MySQL credentials:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/databridge_db
    username: your_mysql_username
    password: your_mysql_password
```

Note: The tables will be automatically created by Hibernate when the application starts (`ddl-auto: update`).

## Running the Application

### Using Maven

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Using IDE

Run the `DatabridgeRestApiApplication` class from your IDE.

## API Endpoints

### Clients

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/clients` | Get all clients |
| GET | `/api/clients/{id}` | Get client by ID |
| POST | `/api/clients` | Create a new client |
| PUT | `/api/clients/{id}` | Update an existing client |
| DELETE | `/api/clients/{id}` | Delete a client |

### Integrations

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/integrations` | Get all integrations |
| GET | `/api/integrations/{id}` | Get integration by ID |
| GET | `/api/integrations/{id}/tickets` | Get integration with support tickets |
| PUT | `/api/integrations/{id}` | Update an existing integration |
| DELETE | `/api/integrations/{id}` | Delete an integration |
| POST | `/api/integrations/{integrationId}/tickets/{ticketId}` | Add support ticket to integration |

### Client-Integration Relations

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/clients/{clientId}/integrations` | Get all integrations for a client |
| POST | `/api/clients/{clientId}/integrations` | Create integration for a client |

### Support Tickets

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tickets` | Get all support tickets |
| GET | `/api/tickets/{id}` | Get support ticket by ID |
| POST | `/api/tickets?integrationId={id}` | Create support ticket for an integration |
| PUT | `/api/tickets/{id}` | Update an existing support ticket |
| DELETE | `/api/tickets/{id}` | Delete a support ticket |

## Testing with Advanced Rest Client (ARC)

1. Import the sample JSON files from the `sample-json` directory for request payloads.

2. **Create a Client:**
   ```
   POST http://localhost:8080/api/clients
   Content-Type: application/json
   
   {
     "name": "John Smith",
     "email": "john.smith@techcorp.com",
     "companyName": "TechCorp Solutions Inc.",
     "phone": "+1-555-0123"
   }
   ```

3. **Create an Integration for a Client:**
   ```
   POST http://localhost:8080/api/clients/{clientId}/integrations
   Content-Type: application/json
   
   {
     "type": "EDI",
     "status": "ACTIVE"
   }
   ```

4. **Create a Support Ticket:**
   ```
   POST http://localhost:8080/api/tickets?integrationId={integrationId}
   Content-Type: application/json
   
   {
     "title": "EDI Connection Timeout Issue",
     "description": "Experiencing intermittent timeouts during peak hours.",
     "priority": "HIGH"
   }
   ```

5. **Get all clients:**
   ```
   GET http://localhost:8080/api/clients
   ```

## Data Models

### Client
- `id` (Long) - Primary Key
- `name` (String, required) - Contact person name
- `email` (String, required, unique) - Contact email
- `companyName` (String, required) - Company name
- `phone` (String) - Phone number

### Integration
- `id` (Long) - Primary Key
- `type` (Enum, required) - EDI, API, or PUNCHOUT
- `status` (Enum, required) - ACTIVE, PENDING, or FAILED
- `client` (Client) - Many-to-One relationship
- `supportTickets` (Set<SupportTicket>) - Many-to-Many relationship

### SupportTicket
- `id` (Long) - Primary Key
- `title` (String, required) - Ticket title
- `description` (String) - Ticket description
- `priority` (Enum, required) - LOW, MEDIUM, or HIGH
- `createdDate` (LocalDateTime) - Auto-generated
- `updatedDate` (LocalDateTime) - Auto-updated
- `integrations` (Set<Integration>) - Many-to-Many relationship

## Error Handling

The API returns standard HTTP status codes:
- `200 OK` - Successful GET requests
- `201 Created` - Successful POST requests
- `204 No Content` - Successful DELETE requests
- `400 Bad Request` - Validation errors or invalid input
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Unexpected errors

Error responses include a JSON body with:
```json
{
  "status": 404,
  "message": "Client not found with ID: 123",
  "timestamp": "2024-01-15T10:30:00"
}
```

## Logging

The application uses SLF4J with Logback for logging. Log levels are configured in `application.yml`:
- INFO for Spring framework
- DEBUG for application-specific logs

## Development Notes

- The application uses `ddl-auto: update` which automatically creates/updates database schema
- Entity relationships are managed through JPA annotations
- Validation annotations are used on entity fields and DTOs
- All service methods are transactional
- DTOs are used to decouple API layer from entities

## Author

**Olivier Niyonshuti Mizero**

Built as a Spring Boot Final Project for demonstrating RESTful API development with JPA and PostgreSQL.

## License

This project is for educational purposes.

## GitHub Repository

[databridge-rest-api](https://github.com/oliviermizero/databridge-rest-api)

## Deployment to GitHub

To push this project to GitHub:

```bash
git init
git add .
git commit -m "Initial commit - DataBridge REST API Project"
git branch -M main
git remote add origin https://github.com/oliviermizero/databridge-rest-api.git
git push -u origin main
```

