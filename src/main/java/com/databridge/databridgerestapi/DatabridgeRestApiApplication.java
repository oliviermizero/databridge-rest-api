package com.databridge.databridgerestapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for DataBridge REST API
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * This is a Spring Boot application that provides RESTful web services
 * for managing clients, integrations, and support tickets for DataBridge Systems.
 */
@SpringBootApplication
public class DatabridgeRestApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(DatabridgeRestApiApplication.class, args);
        System.out.println("DataBridge REST API is running on http://localhost:8080");
    }
}



