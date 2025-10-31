package com.databridge.databridgerestapi.dto;

import com.databridge.databridgerestapi.entity.Integration;
import jakarta.validation.constraints.NotNull;

import java.util.HashSet;
import java.util.Set;

/**
 * Data Transfer Object for Integration entity
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Used for request/response payloads in REST API.
 */
public class IntegrationDTO {

    private Long id;

    @NotNull(message = "Integration type is required")
    private Integration.IntegrationType type;

    @NotNull(message = "Integration status is required")
    private Integration.IntegrationStatus status;

    private Long clientId;
    private String clientName;
    private Set<Long> supportTicketIds;

    // Constructors
    public IntegrationDTO() {
        this.supportTicketIds = new HashSet<>();
    }

    public IntegrationDTO(Long id, Integration.IntegrationType type, Integration.IntegrationStatus status, 
                         Long clientId, String clientName) {
        this.id = id;
        this.type = type;
        this.status = status;
        this.clientId = clientId;
        this.clientName = clientName;
        this.supportTicketIds = new HashSet<>();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integration.IntegrationType getType() {
        return type;
    }

    public void setType(Integration.IntegrationType type) {
        this.type = type;
    }

    public Integration.IntegrationStatus getStatus() {
        return status;
    }

    public void setStatus(Integration.IntegrationStatus status) {
        this.status = status;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public Set<Long> getSupportTicketIds() {
        return supportTicketIds;
    }

    public void setSupportTicketIds(Set<Long> supportTicketIds) {
        this.supportTicketIds = supportTicketIds;
    }
}


