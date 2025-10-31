package com.databridge.databridgerestapi.controller;

import com.databridge.databridgerestapi.dto.IntegrationDTO;
import com.databridge.databridgerestapi.service.IntegrationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Client-Integration operations
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Provides REST API endpoints for managing integrations within the context of clients.
 */
@RestController
@RequestMapping("/api/clients")
public class ClientIntegrationController {

    private static final Logger logger = LoggerFactory.getLogger(ClientIntegrationController.class);
    
    private final IntegrationService integrationService;

    public ClientIntegrationController(IntegrationService integrationService) {
        this.integrationService = integrationService;
    }

    /**
     * GET /api/clients/{clientId}/integrations
     * Get all integrations for a specific client
     */
    @GetMapping("/{clientId}/integrations")
    public ResponseEntity<List<IntegrationDTO>> getIntegrationsByClientId(@PathVariable Long clientId) {
        logger.info("GET /api/clients/{}/integrations - Fetching integrations for client", clientId);
        List<IntegrationDTO> integrations = integrationService.getIntegrationsByClientId(clientId);
        return ResponseEntity.ok(integrations);
    }

    /**
     * POST /api/clients/{clientId}/integrations
     * Create a new integration for a client
     */
    @PostMapping("/{clientId}/integrations")
    public ResponseEntity<IntegrationDTO> createIntegrationForClient(@PathVariable Long clientId,
                                                                     @Valid @RequestBody IntegrationDTO integrationDTO) {
        logger.info("POST /api/clients/{}/integrations - Creating integration for client", clientId);
        IntegrationDTO createdIntegration = integrationService.createIntegration(clientId, integrationDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdIntegration);
    }
}

