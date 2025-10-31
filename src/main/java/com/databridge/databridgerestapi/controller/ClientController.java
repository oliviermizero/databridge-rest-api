package com.databridge.databridgerestapi.controller;

import com.databridge.databridgerestapi.dto.ClientDTO;
import com.databridge.databridgerestapi.service.ClientService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Client operations
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Provides REST API endpoints for Client CRUD operations.
 */
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private static final Logger logger = LoggerFactory.getLogger(ClientController.class);
    
    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    /**
     * GET /api/clients
     * Get all clients
     */
    @GetMapping
    public ResponseEntity<List<ClientDTO>> getAllClients() {
        logger.info("GET /api/clients - Fetching all clients");
        List<ClientDTO> clients = clientService.getAllClients();
        return ResponseEntity.ok(clients);
    }

    /**
     * GET /api/clients/{id}
     * Get a client by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> getClientById(@PathVariable Long id) {
        logger.info("GET /api/clients/{} - Fetching client by ID", id);
        ClientDTO client = clientService.getClientById(id);
        return ResponseEntity.ok(client);
    }

    /**
     * POST /api/clients
     * Create a new client
     */
    @PostMapping
    public ResponseEntity<ClientDTO> createClient(@Valid @RequestBody ClientDTO clientDTO) {
        logger.info("POST /api/clients - Creating new client");
        ClientDTO createdClient = clientService.createClient(clientDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdClient);
    }

    /**
     * PUT /api/clients/{id}
     * Update an existing client
     */
    @PutMapping("/{id}")
    public ResponseEntity<ClientDTO> updateClient(@PathVariable Long id, 
                                                  @Valid @RequestBody ClientDTO clientDTO) {
        logger.info("PUT /api/clients/{} - Updating client", id);
        ClientDTO updatedClient = clientService.updateClient(id, clientDTO);
        return ResponseEntity.ok(updatedClient);
    }

    /**
     * DELETE /api/clients/{id}
     * Delete a client by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        logger.info("DELETE /api/clients/{} - Deleting client", id);
        clientService.deleteClient(id);
        return ResponseEntity.noContent().build();
    }
}

