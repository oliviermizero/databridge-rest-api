package com.databridge.databridgerestapi.controller;

import com.databridge.databridgerestapi.dto.SupportTicketDTO;
import com.databridge.databridgerestapi.service.SupportTicketService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for SupportTicket operations
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Provides REST API endpoints for SupportTicket CRUD operations.
 */
@RestController
@RequestMapping("/api/tickets")
public class SupportTicketController {

    private static final Logger logger = LoggerFactory.getLogger(SupportTicketController.class);
    
    private final SupportTicketService supportTicketService;

    public SupportTicketController(SupportTicketService supportTicketService) {
        this.supportTicketService = supportTicketService;
    }

    /**
     * GET /api/tickets
     * Get all support tickets
     */
    @GetMapping
    public ResponseEntity<List<SupportTicketDTO>> getAllSupportTickets() {
        logger.info("GET /api/tickets - Fetching all support tickets");
        List<SupportTicketDTO> tickets = supportTicketService.getAllSupportTickets();
        return ResponseEntity.ok(tickets);
    }

    /**
     * GET /api/tickets/{id}
     * Get a support ticket by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<SupportTicketDTO> getSupportTicketById(@PathVariable Long id) {
        logger.info("GET /api/tickets/{} - Fetching support ticket by ID", id);
        SupportTicketDTO ticket = supportTicketService.getSupportTicketById(id);
        return ResponseEntity.ok(ticket);
    }

    /**
     * POST /api/tickets
     * Create a new support ticket for an integration
     */
    @PostMapping
    public ResponseEntity<SupportTicketDTO> createSupportTicket(@RequestParam Long integrationId,
                                                                @Valid @RequestBody SupportTicketDTO ticketDTO) {
        logger.info("POST /api/tickets - Creating support ticket for integration {}", integrationId);
        SupportTicketDTO createdTicket = supportTicketService.createSupportTicket(integrationId, ticketDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTicket);
    }

    /**
     * PUT /api/tickets/{id}
     * Update an existing support ticket
     */
    @PutMapping("/{id}")
    public ResponseEntity<SupportTicketDTO> updateSupportTicket(@PathVariable Long id,
                                                               @Valid @RequestBody SupportTicketDTO ticketDTO) {
        logger.info("PUT /api/tickets/{} - Updating support ticket", id);
        SupportTicketDTO updatedTicket = supportTicketService.updateSupportTicket(id, ticketDTO);
        return ResponseEntity.ok(updatedTicket);
    }

    /**
     * DELETE /api/tickets/{id}
     * Delete a support ticket by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupportTicket(@PathVariable Long id) {
        logger.info("DELETE /api/tickets/{} - Deleting support ticket", id);
        supportTicketService.deleteSupportTicket(id);
        return ResponseEntity.noContent().build();
    }
}

