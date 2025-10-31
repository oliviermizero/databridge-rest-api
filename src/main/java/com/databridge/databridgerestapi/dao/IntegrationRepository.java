package com.databridge.databridgerestapi.dao;

import com.databridge.databridgerestapi.entity.Integration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Integration entity
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Provides JPA repository functionality for Integration operations.
 */
@Repository
public interface IntegrationRepository extends JpaRepository<Integration, Long> {
    
    /**
     * Find all integrations for a specific client
     * 
     * @param clientId The ID of the client
     * @return List of integrations for the client
     */
    List<Integration> findByClientId(Long clientId);
    
    /**
     * Find integrations by status
     * 
     * @param status The status to search for
     * @return List of integrations with the specified status
     */
    List<Integration> findByStatus(Integration.IntegrationStatus status);
    
    /**
     * Find integrations by type
     * 
     * @param type The type to search for
     * @return List of integrations with the specified type
     */
    List<Integration> findByType(Integration.IntegrationType type);
}


