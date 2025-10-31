package com.databridge.databridgerestapi.service;

import com.databridge.databridgerestapi.dto.ClientDTO;
import com.databridge.databridgerestapi.entity.Client;
import com.databridge.databridgerestapi.errorhandling.ResourceNotFoundException;
import com.databridge.databridgerestapi.dao.ClientRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for Client operations
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Provides business logic for Client CRUD operations.
 */
@Service
@Transactional
public class ClientService {

    private static final Logger logger = LoggerFactory.getLogger(ClientService.class);
    
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    /**
     * Get all clients
     * 
     * @return List of all clients as DTOs
     */
    public List<ClientDTO> getAllClients() {
        logger.info("Fetching all clients");
        List<Client> clients = clientRepository.findAll();
        return clients.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get a client by ID
     * 
     * @param id The ID of the client
     * @return ClientDTO
     * @throws ResourceNotFoundException if client not found
     */
    public ClientDTO getClientById(Long id) {
        logger.info("Fetching client with ID: {}", id);
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with ID: " + id));
        return convertToDTO(client);
    }

    /**
     * Create a new client
     * 
     * @param clientDTO The client data to create
     * @return Created ClientDTO
     */
    public ClientDTO createClient(ClientDTO clientDTO) {
        logger.info("Creating new client: {}", clientDTO.getEmail());
        
        // Check if email already exists
        if (clientRepository.existsByEmail(clientDTO.getEmail())) {
            throw new IllegalArgumentException("Client with email " + clientDTO.getEmail() + " already exists");
        }
        
        Client client = convertToEntity(clientDTO);
        Client savedClient = clientRepository.save(client);
        logger.info("Client created successfully with ID: {}", savedClient.getId());
        return convertToDTO(savedClient);
    }

    /**
     * Update an existing client
     * 
     * @param id The ID of the client to update
     * @param clientDTO The updated client data
     * @return Updated ClientDTO
     * @throws ResourceNotFoundException if client not found
     */
    public ClientDTO updateClient(Long id, ClientDTO clientDTO) {
        logger.info("Updating client with ID: {}", id);
        Client existingClient = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with ID: " + id));
        
        // Check if email is being changed and if new email already exists
        if (!existingClient.getEmail().equals(clientDTO.getEmail()) && 
            clientRepository.existsByEmail(clientDTO.getEmail())) {
            throw new IllegalArgumentException("Client with email " + clientDTO.getEmail() + " already exists");
        }
        
        BeanUtils.copyProperties(clientDTO, existingClient, "id");
        Client updatedClient = clientRepository.save(existingClient);
        logger.info("Client updated successfully with ID: {}", updatedClient.getId());
        return convertToDTO(updatedClient);
    }

    /**
     * Delete a client by ID
     * 
     * @param id The ID of the client to delete
     * @throws ResourceNotFoundException if client not found
     */
    public void deleteClient(Long id) {
        logger.info("Deleting client with ID: {}", id);
        if (!clientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Client not found with ID: " + id);
        }
        clientRepository.deleteById(id);
        logger.info("Client deleted successfully with ID: {}", id);
    }

    /**
     * Convert Client entity to ClientDTO
     */
    private ClientDTO convertToDTO(Client client) {
        ClientDTO dto = new ClientDTO();
        BeanUtils.copyProperties(client, dto);
        return dto;
    }

    /**
     * Convert ClientDTO to Client entity
     */
    private Client convertToEntity(ClientDTO dto) {
        Client client = new Client();
        BeanUtils.copyProperties(dto, client);
        return client;
    }
}


