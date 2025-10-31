# Complete Testing Setup Guide
## MySQL Workbench + Advanced Rest Client (ARC)

This guide will help you set up MySQL Workbench and Advanced Rest Client to test your DataBridge REST API.

---

## Part 1: Setup MySQL Database

### Step 1: Install MySQL (if not already installed)

**macOS:**
```bash
brew install mysql
brew services start mysql
```

**Verify installation:**
```bash
mysql --version
mysql -u root -p
```

### Step 2: Open MySQL Workbench

1. Launch **MySQL Workbench**
2. Click **"Local instance MySQL"** or your local connection
3. Enter root password if prompted

### Step 3: Create the Database

In MySQL Workbench, click **"File → New Query Tab"** and run:

```sql
-- Create database
CREATE DATABASE IF NOT EXISTS databridge_db;
USE databridge_db;

-- Verify database was created
SHOW DATABASES;
```

### Step 4: Update Your Application Configuration

Edit `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/databridge_db
    username: root                    # Your MySQL username
    password: YOUR_ROOT_PASSWORD      # Your actual MySQL root password
    driver-class-name: com.mysql.cj.jdbc.Driver
```

**Important:** Replace `YOUR_ROOT_PASSWORD` with your actual MySQL root password!

### Step 5: Run Spring Boot Application

Open a terminal in your project directory:

```bash
cd /Users/mizero/Desktop/RESTful
mvn spring-boot:run
```

Wait for this message:
```
DataBridge REST API is running on http://localhost:8080
```

### Step 6: Verify Tables Created

In MySQL Workbench, run:

```sql
USE databridge_db;
SHOW TABLES;
```

You should see:
- clients
- integrations
- support_tickets
- integration_support_tickets

**View table structures:**
```sql
DESCRIBE clients;
DESCRIBE integrations;
DESCRIBE support_tickets;
DESCRIBE integration_support_tickets;
```

---

## Part 2: Setup Advanced Rest Client (ARC)

### Step 1: Install Advanced Rest Client

**macOS:**
```bash
# Using Homebrew
brew install --cask advanced-rest-client

# Or download from:
# https://install.advancedrestclient.com/install
```

**Or use VS Code Extension:**
1. Open VS Code/Cursor
2. Go to Extensions (Cmd+Shift+X)
3. Search: "REST Client" by Huachao Mao
4. Install it

### Step 2: Create ARC Collection File

Create a collection file for your API requests:

**Create file:** `arc-collection.rest` in project root:

```http
### ==========================================
### DataBridge REST API - Test Collection
### ==========================================

### Variables
@baseUrl = http://localhost:8080

### ==========================================
### CLIENT ENDPOINTS
### ==========================================

### 1. GET All Clients
GET {{baseUrl}}/api/clients
Content-Type: application/json

### 2. GET Client by ID
GET {{baseUrl}}/api/clients/1
Content-Type: application/json

### 3. POST Create Client
POST {{baseUrl}}/api/clients
Content-Type: application/json

{
  "name": "John Smith",
  "email": "john.smith@techcorp.com",
  "companyName": "TechCorp Solutions Inc.",
  "phone": "+1-555-0123"
}

### 4. POST Create Another Client (for testing)
POST {{baseUrl}}/api/clients
Content-Type: application/json

{
  "name": "Sarah Johnson",
  "email": "sarah.j@innovatech.com",
  "companyName": "InnovaTech Systems",
  "phone": "+1-555-0456"
}

### 5. PUT Update Client
PUT {{baseUrl}}/api/clients/1
Content-Type: application/json

{
  "name": "John Smith",
  "email": "john.smith@techcorp.com",
  "companyName": "TechCorp Solutions Inc.",
  "phone": "+1-555-9999"
}

### 6. DELETE Client
DELETE {{baseUrl}}/api/clients/2
Content-Type: application/json

### ==========================================
### INTEGRATION ENDPOINTS
### ==========================================

### 7. GET All Integrations
GET {{baseUrl}}/api/integrations
Content-Type: application/json

### 8. GET Integration by ID
GET {{baseUrl}}/api/integrations/1
Content-Type: application/json

### 9. GET Integrations by Client ID
GET {{baseUrl}}/api/clients/1/integrations
Content-Type: application/json

### 10. POST Create Integration for Client
POST {{baseUrl}}/api/clients/1/integrations
Content-Type: application/json

{
  "type": "EDI",
  "status": "ACTIVE"
}

### 11. POST Create Another Integration
POST {{baseUrl}}/api/clients/1/integrations
Content-Type: application/json

{
  "type": "API",
  "status": "PENDING"
}

### 12. PUT Update Integration
PUT {{baseUrl}}/api/integrations/1
Content-Type: application/json

{
  "type": "EDI",
  "status": "FAILED"
}

### 13. GET Integration with Support Tickets
GET {{baseUrl}}/api/integrations/1/tickets
Content-Type: application/json

### 14. DELETE Integration
DELETE {{baseUrl}}/api/integrations/2
Content-Type: application/json

### ==========================================
### SUPPORT TICKET ENDPOINTS
### ==========================================

### 15. GET All Support Tickets
GET {{baseUrl}}/api/tickets
Content-Type: application/json

### 16. GET Support Ticket by ID
GET {{baseUrl}}/api/tickets/1
Content-Type: application/json

### 17. POST Create Support Ticket
POST {{baseUrl}}/api/tickets?integrationId=1
Content-Type: application/json

{
  "title": "EDI Connection Timeout Issue",
  "description": "We are experiencing intermittent timeout issues with our EDI integration. The connection drops frequently during peak hours.",
  "priority": "HIGH"
}

### 18. POST Create Another Support Ticket
POST {{baseUrl}}/api/tickets?integrationId=1
Content-Type: application/json

{
  "title": "API Rate Limit Exceeded",
  "description": "Getting 429 errors when making more than 100 requests per minute.",
  "priority": "MEDIUM"
}

### 19. PUT Update Support Ticket
PUT {{baseUrl}}/api/tickets/1
Content-Type: application/json

{
  "title": "EDI Connection Timeout Issue - RESOLVED",
  "description": "Issue resolved by increasing connection pool size from 10 to 50.",
  "priority": "LOW"
}

### 20. DELETE Support Ticket
DELETE {{baseUrl}}/api/tickets/2
Content-Type: application/json

### ==========================================
### RELATIONSHIP ENDPOINTS
### ==========================================

### 21. POST Add Support Ticket to Integration
POST {{baseUrl}}/api/integrations/1/tickets/1
Content-Type: application/json

### ==========================================
### ERROR TESTING
### ==========================================

### 22. GET Non-existent Client (should return 404)
GET {{baseUrl}}/api/clients/999
Content-Type: application/json

### 23. POST Invalid Client Data (should return 400)
POST {{baseUrl}}/api/clients
Content-Type: application/json

{
  "name": "",
  "email": "invalid-email"
}

### ==========================================
### VERIFICATION QUERIES
### ==========================================

### Run these in MySQL Workbench to verify data:

-- View all clients
SELECT * FROM clients;

-- View all integrations
SELECT * FROM integrations;

-- View all support tickets
SELECT * FROM support_tickets;

-- View join table
SELECT * FROM integration_support_tickets;

-- View relationships
SELECT 
    c.id, c.company_name, c.email,
    i.id as integration_id, i.type, i.status
FROM clients c
LEFT JOIN integrations i ON c.id = i.client_id;

-- View integration with tickets
SELECT 
    i.id as integration_id, i.type, i.status,
    st.id as ticket_id, st.title, st.priority
FROM integrations i
LEFT JOIN integration_support_tickets ist ON i.id = ist.integration_id
LEFT JOIN support_tickets st ON ist.support_ticket_id = st.id;
```

---

## Part 3: Testing the API

### Option A: Using Advanced Rest Client App

1. **Open Advanced Rest Client**
2. **File → Import → From File**
3. Select `arc-collection.rest`
4. Click through each request
5. See responses

### Option B: Using REST Client VS Code Extension

1. **Open VS Code/Cursor**
2. **File → Open File**
3. Select `arc-collection.rest`
4. Click **"Send Request"** above each `###` header
5. See responses in side panel

### Option C: Using cURL

```bash
# Test GET all clients
curl http://localhost:8080/api/clients

# Test POST create client
curl -X POST http://localhost:8080/api/clients \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Smith",
    "email": "john@example.com",
    "companyName": "TechCorp",
    "phone": "+1-555-0123"
  }'

# Test GET client by ID
curl http://localhost:8080/api/clients/1
```

---

## Testing Workflow

### Recommended Testing Order:

**Phase 1: Clients**
1. GET all clients (should return empty array `[]`)
2. POST create client 1
3. POST create client 2
4. GET all clients (should return 2 clients)
5. GET client by ID 1
6. PUT update client 1
7. GET client 1 (verify update)

**Phase 2: Integrations**
8. GET all integrations (should return empty)
9. POST create integration for client 1
10. POST create another integration for client 1
11. GET integrations by client ID 1 (should return 2 integrations)
12. GET all integrations

**Phase 3: Support Tickets**
13. POST create support ticket for integration 1
14. POST create another support ticket
15. GET all tickets
16. GET ticket by ID 1

**Phase 4: Relationships**
17. GET integration with tickets (integration ID 1)
18. Verify ticket is linked

**Phase 5: Cleanup**
19. DELETE ticket
20. DELETE integration
21. DELETE client

---

## Expected Responses

### Successful GET Response:
```json
[
  {
    "id": 1,
    "name": "John Smith",
    "email": "john.smith@techcorp.com",
    "companyName": "TechCorp Solutions Inc.",
    "phone": "+1-555-0123"
  }
]
```

### Successful POST Response:
```json
{
  "id": 1,
  "name": "John Smith",
  "email": "john.smith@techcorp.com",
  "companyName": "TechCorp Solutions Inc.",
  "phone": "+1-555-0123"
}
```

### Error Response (404):
```json
{
  "status": 404,
  "message": "Client not found with ID: 999",
  "timestamp": "2024-10-31T09:45:00"
}
```

---

## Troubleshooting

### Problem: "Cannot connect to localhost:8080"
**Solution:** 
- Check if Spring Boot is running: `ps aux | grep spring-boot`
- Check logs for errors
- Verify port 8080 is not in use

### Problem: "Failed to connect to database"
**Solution:**
- Verify MySQL is running: `brew services list`
- Check username/password in `application.yml`
- Test connection: `mysql -u root -p`

### Problem: "Tables not created"
**Solution:**
- Check `ddl-auto: update` in `application.yml`
- Look for Hibernate logs in console
- Manually create tables using `database/schema.sql`

### Problem: "CORS errors in ARC"
**Solution:**
- This shouldn't happen with local requests
- If using browser ARC, make sure URL is correct

---

## Verify Data in MySQL Workbench

After testing, verify data in MySQL Workbench:

```sql
USE databridge_db;

-- View all data
SELECT * FROM clients;
SELECT * FROM integrations;
SELECT * FROM support_tickets;
SELECT * FROM integration_support_tickets;

-- Count records
SELECT 'Clients' as Table_Name, COUNT(*) as Count FROM clients
UNION ALL
SELECT 'Integrations', COUNT(*) FROM integrations
UNION ALL
SELECT 'Support_Tickets', COUNT(*) FROM support_tickets;
```

---

**Now you're ready to test your REST API! **

