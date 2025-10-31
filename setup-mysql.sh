#!/bin/bash

# DataBridge REST API - MySQL Setup Script
# This script helps set up your MySQL database

echo "========================================="
echo "DataBridge REST API - MySQL Setup"
echo "========================================="
echo ""

# Colors for output
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Step 1: Check MySQL service
echo "Step 1: Checking MySQL service..."
if brew services list | grep -q "mysql.*started"; then
    echo -e "${GREEN}✓ MySQL is running${NC}"
else
    echo -e "${YELLOW}⚠ MySQL is not running${NC}"
    echo "Starting MySQL..."
    brew services start mysql
    sleep 3
    if brew services list | grep -q "mysql.*started"; then
        echo -e "${GREEN}✓ MySQL started successfully${NC}"
    else
        echo -e "${RED}✗ Failed to start MySQL${NC}"
        exit 1
    fi
fi
echo ""

# Step 2: Prompt for MySQL root password
echo "Step 2: Database setup"
read -sp "Enter MySQL root password: " ILockthis99!!
echo ""
echo ""

# Step 3: Create database
echo "Step 3: Creating database..."
mysql -u root -p"$mysql_password" -e "CREATE DATABASE IF NOT EXISTS databridge_db;" 2>/dev/null

if [ $? -eq 0 ]; then
    echo -e "${GREEN}✓ Database 'databridge_db' created successfully${NC}"
else
    echo -e "${RED}✗ Failed to create database${NC}"
    echo "Please check your MySQL credentials"
    exit 1
fi
echo ""

# Step 4: Show tables (will be empty until Spring Boot runs)
echo "Step 4: Checking existing tables..."
echo "Current tables in databridge_db:"
mysql -u root -p"$mysql_password" databridge_db -e "SHOW TABLES;" 2>/dev/null
echo ""

# Step 5: Update application.yml reminder
echo "Step 5: Configuration reminder"
echo -e "${YELLOW}⚠ IMPORTANT: Update your MySQL password in src/main/resources/application.yml${NC}"
echo "Current configuration location:"
echo "  File: src/main/resources/application.yml"
echo "  Update line: password: yourpassword"
echo ""

# Step 6: Instructions
echo "========================================="
echo "Next Steps:"
echo "========================================="
echo "1. Update src/main/resources/application.yml with your MySQL password"
echo "2. Run: mvn spring-boot:run"
echo "3. Wait for: 'DataBridge REST API is running on http://localhost:8080'"
echo "4. In MySQL Workbench, refresh and verify tables are created"
echo "5. Import arc-collection.rest in Advanced Rest Client"
echo "6. Start testing your API endpoints!"
echo ""
echo -e "${GREEN}✓ Setup complete!${NC}"
echo ""

