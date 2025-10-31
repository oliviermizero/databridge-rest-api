package com.databridge.databridgerestapi.service;

import com.databridge.databridgerestapi.dto.SupportTicketDTO;
import com.databridge.databridgerestapi.entity.Integration;
import com.databridge.databridgerestapi.entity.SupportTicket;
import com.databridge.databridgerestapi.errorhandling.ResourceNotFoundException;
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
 * Service class for SupportTicket operations
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Provides business logic for SupportTicket CRUD operations.
 */
@Service
@Transactional
public class SupportTicketService {

    private static final Logger logger = LoggerFactory.getLogger(SupportTicketService.class);
    
    private final SupportTicketRepository supportTicketRepository;
    private final IntegrationRepository integrationRepository;

    public SupportTicketService(SupportTicketRepository supportTicketRepository,
                                IntegrationRepository integrationRepository) {
        this.supportTicketRepository = supportTicketRepository;
        this.integrationRepository = integrationRepository;
    }

    /**
     * Get all support tickets
     * 
     * @return List of all support tickets as DTOs
     */
    public List<SupportTicketDTO> getAllSupportTickets() {
        logger.info("Fetching all support tickets");
        List<SupportTicket> tickets = supportTicketRepository.findAll();
        return tickets.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get a support ticket by ID
     * 
     * @param id The ID of the support ticket
     * @return SupportTicketDTO
     * @throws ResourceNotFoundException if ticket not found
     */
    public SupportTicketDTO getSupportTicketById(Long id) {
        logger.info("Fetching support ticket with ID: {}", id);
        SupportTicket ticket = supportTicketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Support ticket not found with ID: " + id));
        return convertToDTO(ticket);
    }

    /**
     * Create a new support ticket for an integration
     * 
     * @param integrationId The ID of the integration
     * @param ticketDTO The ticket data to create
     * @return Created SupportTicketDTO
     * @throws ResourceNotFoundException if integration not found
     */
    public SupportTicketDTO createSupportTicket(Long integrationId, SupportTicketDTO ticketDTO) {
        logger.info("Creating new support ticket for integration ID: {}", integrationId);
        Integration integration = integrationRepository.findById(integrationId)
                .orElseThrow(() -> new ResourceNotFoundException("Integration not found with ID: " + integrationId));
        
        SupportTicket ticket = new SupportTicket();
        ticket.setTitle(ticketDTO.getTitle());
        ticket.setDescription(ticketDTO.getDescription());
        ticket.setPriority(ticketDTO.getPriority());
        
        SupportTicket savedTicket = supportTicketRepository.save(ticket);
        integration.addSupportTicket(savedTicket);
        integrationRepository.save(integration);
        
        logger.info("Support ticket created successfully with ID: {}", savedTicket.getId());
        return convertToDTO(savedTicket);
    }

    /**
     * Update an existing support ticket
     * 
     * @param id The ID of the support ticket to update
     * @param ticketDTO The updated ticket data
     * @return Updated SupportTicketDTO
     * @throws ResourceNotFoundException if ticket not found
     */
    public SupportTicketDTO updateSupportTicket(Long id, SupportTicketDTO ticketDTO) {
        logger.info("Updating support ticket with ID: {}", id);
        SupportTicket existingTicket = supportTicketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Support ticket not found with ID: " + id));
        
        BeanUtils.copyProperties(ticketDTO, existingTicket, "id", "createdDate");
        
        SupportTicket updatedTicket = supportTicketRepository.save(existingTicket);
        logger.info("Support ticket updated successfully with ID: {}", updatedTicket.getId());
        return convertToDTO(updatedTicket);
    }

    /**
     * Delete a support ticket by ID
     * 
     * @param id The ID of the support ticket to delete
     * @throws ResourceNotFoundException if ticket not found
     */
    public void deleteSupportTicket(Long id) {
        logger.info("Deleting support ticket with ID: {}", id);
        if (!supportTicketRepository.existsById(id)) {
            throw new ResourceNotFoundException("Support ticket not found with ID: " + id);
        }
        supportTicketRepository.deleteById(id);
        logger.info("Support ticket deleted successfully with ID: {}", id);
    }

    /**
     * Convert SupportTicket entity to SupportTicketDTO
     */
    private SupportTicketDTO convertToDTO(SupportTicket ticket) {
        SupportTicketDTO dto = new SupportTicketDTO();
        BeanUtils.copyProperties(ticket, dto);
        Set<Long> integrationIds = ticket.getIntegrations().stream()
                .map(Integration::getId)
                .collect(Collectors.toSet());
        dto.setIntegrationIds(integrationIds);
        return dto;
    }
}

