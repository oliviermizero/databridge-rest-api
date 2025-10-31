package com.databridge.databridgerestapi.dao;

import com.databridge.databridgerestapi.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Client entity
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Provides JPA repository functionality for Client operations.
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    
    /**
     * Find a client by email
     * 
     * @param email The email to search for
     * @return Optional containing the Client if found
     */
    Optional<Client> findByEmail(String email);
    
    /**
     * Check if a client exists by email
     * 
     * @param email The email to check
     * @return true if exists, false otherwise
     */
    boolean existsByEmail(String email);
}


