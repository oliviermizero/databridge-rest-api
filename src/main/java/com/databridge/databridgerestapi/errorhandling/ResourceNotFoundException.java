package com.databridge.databridgerestapi.errorhandling;

/**
 * Custom exception for resource not found scenarios
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 */
public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

