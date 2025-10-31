# DataBridge REST API Endpoints

Complete list of all available REST endpoints for testing with Advanced Rest Client (ARC) or Postman.

## Base URL
```
http://localhost:8080
```

---

## Clients

### GET All Clients
```http
GET /api/clients
```

**Response:** Array of Client objects

### GET Client by ID
```http
GET /api/clients/{id}
```

**Example:**
```http
GET /api/clients/1
```

**Response:** Single Client object

### POST Create Client
```http
POST /api/clients
Content-Type: application/json
```

**Request Body:**
```json
{
  "name": "John Smith",
  "email": "john.smith@techcorp.com",
  "companyName": "TechCorp Solutions Inc.",
  "phone": "+1-555-0123"
}
```

**Response:** Created Client object with ID

### PUT Update Client
```http
PUT /api/clients/{id}
Content-Type: application/json
```

**Example:**
```http
PUT /api/clients/1
```

**Request Body:** Same as POST

**Response:** Updated Client object

### DELETE Client
```http
DELETE /api/clients/{id}
```

**Example:**
```http
DELETE /api/clients/1
```

**Response:** 204 No Content

---

## Integrations

### GET All Integrations
```http
GET /api/integrations
```

**Response:** Array of Integration objects

### GET Integration by ID
```http
GET /api/integrations/{id}
```

**Example:**
```http
GET /api/integrations/1
```

### GET Integration with Support Tickets
```http
GET /api/integrations/{id}/tickets
```

**Example:**
```http
GET /api/integrations/1/tickets
```

**Response:** Integration object with `supportTicketIds` array

### PUT Update Integration
```http
PUT /api/integrations/{id}
Content-Type: application/json
```

**Request Body:**
```json
{
  "type": "API",
  "status": "PENDING"
}
```

**Valid Types:** `EDI`, `API`, `PUNCHOUT`  
**Valid Statuses:** `ACTIVE`, `PENDING`, `FAILED`

### POST Add Support Ticket to Integration
```http
POST /api/integrations/{integrationId}/tickets/{ticketId}
```

**Example:**
```http
POST /api/integrations/1/tickets/5
```

**Response:** Updated Integration object

### DELETE Integration
```http
DELETE /api/integrations/{id}
```

---

## 👥 Client-Integration Relations

### GET All Integrations for a Client
```http
GET /api/clients/{clientId}/integrations
```

**Example:**
```http
GET /api/clients/1/integrations
```

**Response:** Array of Integration objects for the specified client

### POST Create Integration for a Client
```http
POST /api/clients/{clientId}/integrations
Content-Type: application/json
```

**Example:**
```http
POST /api/clients/1/integrations
```

**Request Body:**
```json
{
  "type": "EDI",
  "status": "ACTIVE"
}
```

**Response:** Created Integration object with ID and client information

---

## Support Tickets

### GET All Support Tickets
```http
GET /api/tickets
```

**Response:** Array of SupportTicket objects

### GET Support Ticket by ID
```http
GET /api/tickets/{id}
```

**Example:**
```http
GET /api/tickets/1
```

### POST Create Support Ticket
```http
POST /api/tickets?integrationId={integrationId}
Content-Type: application/json
```

**Example:**
```http
POST /api/tickets?integrationId=1
```

**Request Body:**
```json
{
  "title": "EDI Connection Timeout Issue",
  "description": "We are experiencing intermittent timeout issues with our EDI integration. The connection drops frequently during peak hours.",
  "priority": "HIGH"
}
```

**Valid Priorities:** `LOW`, `MEDIUM`, `HIGH`

**Response:** Created SupportTicket object with ID and timestamps

### PUT Update Support Ticket
```http
PUT /api/tickets/{id}
Content-Type: application/json
```

**Example:**
```http
PUT /api/tickets/1
```

**Request Body:**
```json
{
  "title": "EDI Connection Timeout Issue",
  "description": "Issue resolved after increasing connection pool size.",
  "priority": "MEDIUM"
}
```

**Note:** `createdDate` cannot be updated

### DELETE Support Ticket
```http
DELETE /api/tickets/{id}
```

**Example:**
```http
DELETE /api/tickets/1
```

**Response:** 204 No Content

---

## Testing Flow Example

### Step 1: Create a Client
```http
POST /api/clients
```
Use: `sample-json/client_post.json`

### Step 2: Create an Integration for the Client
```http
POST /api/clients/{clientId}/integrations
```
Use: `sample-json/integration_post.json`  
Note the `clientId` from Step 1 response

### Step 3: Create a Support Ticket
```http
POST /api/tickets?integrationId={integrationId}
```
Use: `sample-json/supportticket_post.json`  
Note the `integrationId` from Step 2 response

### Step 4: Verify Relationships
```http
GET /api/integrations/{integrationId}/tickets
```
Should return integration with the ticket you just created

---

## Error Responses

### 400 Bad Request
```json
{
  "status": 400,
  "message": "Validation failed",
  "errors": {
    "email": "Email should be valid",
    "name": "Name is required"
  },
  "timestamp": "2024-01-15T10:30:00"
}
```

### 404 Not Found
```json
{
  "status": 404,
  "message": "Client not found with ID: 999",
  "timestamp": "2024-01-15T10:30:00"
}
```

### 500 Internal Server Error
```json
{
  "status": 500,
  "message": "An unexpected error occurred",
  "timestamp": "2024-01-15T10:30:00"
}
```

---

## Quick Reference

| Entity | CRUD Operations | Relationships |
|--------|----------------|---------------|
| Client | Create, Read, Update, Delete | 1:N with Integration |
| Integration | Create, Read, Update, Delete | N:1 with Client, M:N with SupportTicket |
| SupportTicket | Create, Read, Update, Delete | M:N with Integration |

---

**Author:** Olivier Niyonshuti Mizero  
**Project:** DataBridge REST API  
**Version:** 1.0.0

