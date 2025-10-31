package com.databridge.databridgerestapi.dao;

import com.databridge.databridgerestapi.entity.SupportTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for SupportTicket entity
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Provides JPA repository functionality for SupportTicket operations.
 */
@Repository
public interface SupportTicketRepository extends JpaRepository<SupportTicket, Long> {
    
    /**
     * Find all tickets by priority
     * 
     * @param priority The priority to search for
     * @return List of tickets with the specified priority
     */
    List<SupportTicket> findByPriority(SupportTicket.Priority priority);
}


