package com.databridge.databridgerestapi.service;

import com.databridge.databridgerestapi.dto.IntegrationDTO;
import com.databridge.databridgerestapi.entity.Client;
import com.databridge.databridgerestapi.entity.Integration;
import com.databridge.databridgerestapi.entity.SupportTicket;
import com.databridge.databridgerestapi.errorhandling.ResourceNotFoundException;
import com.databridge.databridgerestapi.dao.ClientRepository;
import com.databridge.databridgerestapi.dao.IntegrationRepository;
import com.databridge.databridgerestapi.dao.SupportTicketRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Service class for Integration operations
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Provides business logic for Integration CRUD operations.
 */
@Service
@Transactional
public class IntegrationService {

    private static final Logger logger = LoggerFactory.getLogger(IntegrationService.class);
    
    private final IntegrationRepository integrationRepository;
    private final ClientRepository clientRepository;
    private final SupportTicketRepository supportTicketRepository;

    public IntegrationService(IntegrationRepository integrationRepository,
                              ClientRepository clientRepository,
                              SupportTicketRepository supportTicketRepository) {
        this.integrationRepository = integrationRepository;
        this.clientRepository = clientRepository;
        this.supportTicketRepository = supportTicketRepository;
    }

    /**
     * Get all integrations
     * 
     * @return List of all integrations as DTOs
     */
    public List<IntegrationDTO> getAllIntegrations() {
        logger.info("Fetching all integrations");
        List<Integration> integrations = integrationRepository.findAll();
        return integrations.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get an integration by ID
     * 
     * @param id The ID of the integration
     * @return IntegrationDTO
     * @throws ResourceNotFoundException if integration not found
     */
    public IntegrationDTO getIntegrationById(Long id) {
        logger.info("Fetching integration with ID: {}", id);
        Integration integration = integrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Integration not found with ID: " + id));
        return convertToDTO(integration);
    }

    /**
     * Get all integrations for a specific client
     * 
     * @param clientId The ID of the client
     * @return List of IntegrationDTOs for the client
     */
    public List<IntegrationDTO> getIntegrationsByClientId(Long clientId) {
        logger.info("Fetching integrations for client ID: {}", clientId);
        List<Integration> integrations = integrationRepository.findByClientId(clientId);
        return integrations.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get an integration with its support tickets
     * 
     * @param id The ID of the integration
     * @return IntegrationDTO with support tickets
     * @throws ResourceNotFoundException if integration not found
     */
    public IntegrationDTO getIntegrationWithTickets(Long id) {
        logger.info("Fetching integration with ID: {} and its support tickets", id);
        Integration integration = integrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Integration not found with ID: " + id));
        return convertToDTOWithTickets(integration);
    }

    /**
     * Create a new integration for a client
     * 
     * @param clientId The ID of the client
     * @param integrationDTO The integration data to create
     * @return Created IntegrationDTO
     * @throws ResourceNotFoundException if client not found
     */
    public IntegrationDTO createIntegration(Long clientId, IntegrationDTO integrationDTO) {
        logger.info("Creating new integration for client ID: {}", clientId);
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with ID: " + clientId));
        
        Integration integration = new Integration();
        integration.setType(integrationDTO.getType());
        integration.setStatus(integrationDTO.getStatus());
        integration.setClient(client);
        
        Integration savedIntegration = integrationRepository.save(integration);
        logger.info("Integration created successfully with ID: {}", savedIntegration.getId());
        return convertToDTO(savedIntegration);
    }

    /**
     * Add a support ticket to an integration
     * 
     * @param integrationId The ID of the integration
     * @param supportTicketId The ID of the support ticket
     * @return Updated IntegrationDTO
     * @throws ResourceNotFoundException if integration or ticket not found
     */
    public IntegrationDTO addSupportTicketToIntegration(Long integrationId, Long supportTicketId) {
        logger.info("Adding support ticket {} to integration {}", supportTicketId, integrationId);
        Integration integration = integrationRepository.findById(integrationId)
                .orElseThrow(() -> new ResourceNotFoundException("Integration not found with ID: " + integrationId));
        SupportTicket supportTicket = supportTicketRepository.findById(supportTicketId)
                .orElseThrow(() -> new ResourceNotFoundException("Support ticket not found with ID: " + supportTicketId));
        
        integration.addSupportTicket(supportTicket);
        Integration updatedIntegration = integrationRepository.save(integration);
        logger.info("Support ticket added successfully to integration {}", integrationId);
        return convertToDTO(updatedIntegration);
    }

    /**
     * Update an existing integration
     * 
     * @param id The ID of the integration to update
     * @param integrationDTO The updated integration data
     * @return Updated IntegrationDTO
     * @throws ResourceNotFoundException if integration not found
     */
    public IntegrationDTO updateIntegration(Long id, IntegrationDTO integrationDTO) {
        logger.info("Updating integration with ID: {}", id);
        Integration existingIntegration = integrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Integration not found with ID: " + id));
        
        existingIntegration.setType(integrationDTO.getType());
        existingIntegration.setStatus(integrationDTO.getStatus());
        
        Integration updatedIntegration = integrationRepository.save(existingIntegration);
        logger.info("Integration updated successfully with ID: {}", updatedIntegration.getId());
        return convertToDTO(updatedIntegration);
    }

    /**
     * Delete an integration by ID
     * 
     * @param id The ID of the integration to delete
     * @throws ResourceNotFoundException if integration not found
     */
    public void deleteIntegration(Long id) {
        logger.info("Deleting integration with ID: {}", id);
        if (!integrationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Integration not found with ID: " + id);
        }
        integrationRepository.deleteById(id);
        logger.info("Integration deleted successfully with ID: {}", id);
    }

    /**
     * Convert Integration entity to IntegrationDTO
     */
    private IntegrationDTO convertToDTO(Integration integration) {
        IntegrationDTO dto = new IntegrationDTO();
        BeanUtils.copyProperties(integration, dto);
        if (integration.getClient() != null) {
            dto.setClientId(integration.getClient().getId());
            dto.setClientName(integration.getClient().getCompanyName());
        }
        return dto;
    }

    /**
     * Convert Integration entity to IntegrationDTO with support tickets
     */
    private IntegrationDTO convertToDTOWithTickets(Integration integration) {
        IntegrationDTO dto = convertToDTO(integration);
        Set<Long> ticketIds = integration.getSupportTickets().stream()
                .map(SupportTicket::getId)
                .collect(Collectors.toSet());
        dto.setSupportTicketIds(ticketIds);
        return dto;
    }
}

