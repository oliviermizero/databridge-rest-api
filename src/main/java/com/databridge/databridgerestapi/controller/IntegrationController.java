package com.databridge.databridgerestapi.controller;

import com.databridge.databridgerestapi.dto.IntegrationDTO;
import com.databridge.databridgerestapi.service.IntegrationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Integration operations
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Provides REST API endpoints for Integration CRUD operations.
 */
@RestController
@RequestMapping("/api/integrations")
public class IntegrationController {

    private static final Logger logger = LoggerFactory.getLogger(IntegrationController.class);
    
    private final IntegrationService integrationService;

    public IntegrationController(IntegrationService integrationService) {
        this.integrationService = integrationService;
    }

    /**
     * GET /api/integrations
     * Get all integrations
     */
    @GetMapping
    public ResponseEntity<List<IntegrationDTO>> getAllIntegrations() {
        logger.info("GET /api/integrations - Fetching all integrations");
        List<IntegrationDTO> integrations = integrationService.getAllIntegrations();
        return ResponseEntity.ok(integrations);
    }

    /**
     * GET /api/integrations/{id}
     * Get an integration by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<IntegrationDTO> getIntegrationById(@PathVariable Long id) {
        logger.info("GET /api/integrations/{} - Fetching integration by ID", id);
        IntegrationDTO integration = integrationService.getIntegrationById(id);
        return ResponseEntity.ok(integration);
    }

    /**
     * GET /api/integrations/{id}/tickets
     * Get an integration with its support tickets
     */
    @GetMapping("/{id}/tickets")
    public ResponseEntity<IntegrationDTO> getIntegrationWithTickets(@PathVariable Long id) {
        logger.info("GET /api/integrations/{}/tickets - Fetching integration with tickets", id);
        IntegrationDTO integration = integrationService.getIntegrationWithTickets(id);
        return ResponseEntity.ok(integration);
    }

    /**
     * PUT /api/integrations/{id}
     * Update an existing integration
     */
    @PutMapping("/{id}")
    public ResponseEntity<IntegrationDTO> updateIntegration(@PathVariable Long id, 
                                                           @Valid @RequestBody IntegrationDTO integrationDTO) {
        logger.info("PUT /api/integrations/{} - Updating integration", id);
        IntegrationDTO updatedIntegration = integrationService.updateIntegration(id, integrationDTO);
        return ResponseEntity.ok(updatedIntegration);
    }

    /**
     * POST /api/integrations/{integrationId}/tickets/{ticketId}
     * Add a support ticket to an integration
     */
    @PostMapping("/{integrationId}/tickets/{ticketId}")
    public ResponseEntity<IntegrationDTO> addSupportTicketToIntegration(@PathVariable Long integrationId,
                                                                        @PathVariable Long ticketId) {
        logger.info("POST /api/integrations/{}/tickets/{} - Adding ticket to integration", integrationId, ticketId);
        IntegrationDTO updatedIntegration = integrationService.addSupportTicketToIntegration(integrationId, ticketId);
        return ResponseEntity.ok(updatedIntegration);
    }

    /**
     * DELETE /api/integrations/{id}
     * Delete an integration by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIntegration(@PathVariable Long id) {
        logger.info("DELETE /api/integrations/{} - Deleting integration", id);
        integrationService.deleteIntegration(id);
        return ResponseEntity.noContent().build();
    }
}

