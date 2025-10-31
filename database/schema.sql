-- ==========================================
-- DataBridge REST API - Database Schema
-- MySQL Database Script
-- ==========================================
-- Author: Olivier Mizero
-- Project: DataBridge REST API
-- Version: 1.0.0
-- ==========================================

-- Create Database
CREATE DATABASE IF NOT EXISTS databridge_db;
USE databridge_db;

-- Note: Hibernate will automatically create tables with ddl-auto: update
-- This file is for reference and manual verification

-- ==========================================
-- TABLE: clients
-- Description: Stores client/company information
-- ==========================================
CREATE TABLE IF NOT EXISTS clients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    company_name VARCHAR(255) NOT NULL,
    phone VARCHAR(255)
);

-- ==========================================
-- TABLE: integrations
-- Description: Stores integration connections for clients
-- Relationships: Many-to-One with clients
-- ==========================================
CREATE TABLE IF NOT EXISTS integrations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    type VARCHAR(255) NOT NULL,
    status VARCHAR(255) NOT NULL,
    client_id BIGINT NOT NULL,
    FOREIGN KEY (client_id) REFERENCES clients(id) ON DELETE CASCADE,
    INDEX idx_client_id (client_id)
);

-- ==========================================
-- TABLE: support_tickets
-- Description: Stores support tickets/issues
-- Relationships: Many-to-Many with integrations
-- ==========================================
CREATE TABLE IF NOT EXISTS support_tickets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    priority VARCHAR(255) NOT NULL,
    created_date DATETIME(6) NOT NULL,
    updated_date DATETIME(6)
);

-- ==========================================
-- TABLE: integration_support_tickets (Join Table)
-- Description: Links integrations to support tickets
-- Relationships: Many-to-Many between integrations and support_tickets
-- ==========================================
CREATE TABLE IF NOT EXISTS integration_support_tickets (
    integration_id BIGINT NOT NULL,
    support_ticket_id BIGINT NOT NULL,
    PRIMARY KEY (integration_id, support_ticket_id),
    FOREIGN KEY (integration_id) REFERENCES integrations(id) ON DELETE CASCADE,
    FOREIGN KEY (support_ticket_id) REFERENCES support_tickets(id) ON DELETE CASCADE
);

-- ==========================================
-- SAMPLE DATA
-- ==========================================

-- Insert Sample Client
INSERT INTO clients (name, email, company_name, phone) 
VALUES ('John Smith', 'john.smith@techcorp.com', 'TechCorp Solutions Inc.', '+1-555-0123');

-- Insert Sample Integration
INSERT INTO integrations (type, status, client_id) 
VALUES ('EDI', 'ACTIVE', 1);

-- Insert Sample Support Ticket
INSERT INTO support_tickets (title, description, priority, created_date, updated_date) 
VALUES ('EDI Connection Timeout Issue', 
        'We are experiencing intermittent timeout issues with our EDI integration. The connection drops frequently during peak hours.',
        'HIGH', 
        NOW(), 
        NOW());

-- Link Integration and Support Ticket
INSERT INTO integration_support_tickets (integration_id, support_ticket_id) 
VALUES (1, 1);

-- ==========================================
-- VERIFICATION QUERIES
-- ==========================================

-- Show all tables
SHOW TABLES;

-- Describe each table
DESCRIBE clients;
DESCRIBE integrations;
DESCRIBE support_tickets;
DESCRIBE integration_support_tickets;

-- View all data
SELECT * FROM clients;
SELECT * FROM integrations;
SELECT * FROM support_tickets;
SELECT * FROM integration_support_tickets;

-- View relationships
SELECT 
    c.id as client_id,
    c.company_name,
    i.id as integration_id,
    i.type,
    i.status
FROM clients c
LEFT JOIN integrations i ON c.id = i.client_id;

SELECT 
    i.id as integration_id,
    i.type,
    i.status,
    st.id as ticket_id,
    st.title,
    st.priority
FROM integrations i
LEFT JOIN integration_support_tickets ist ON i.id = ist.integration_id
LEFT JOIN support_tickets st ON ist.support_ticket_id = st.id;

-- ==========================================
-- NOTES
-- ==========================================
-- 1. Hibernate uses GenerationType.IDENTITY which maps to AUTO_INCREMENT in MySQL
-- 2. Enum types are stored as VARCHAR(255) in MySQL
-- 3. Dates use DATETIME(6) to support microseconds
-- 4. ON DELETE CASCADE ensures data integrity when parent records are deleted
-- 5. Foreign key indexes improve query performance

