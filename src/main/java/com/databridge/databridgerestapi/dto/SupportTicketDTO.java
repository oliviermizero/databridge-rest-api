package com.databridge.databridgerestapi.dto;

import com.databridge.databridgerestapi.entity.SupportTicket;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Data Transfer Object for SupportTicket entity
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * Used for request/response payloads in REST API.
 */
public class SupportTicketDTO {

    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotNull(message = "Priority is required")
    private SupportTicket.Priority priority;

    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private Set<Long> integrationIds;

    // Constructors
    public SupportTicketDTO() {
        this.integrationIds = new HashSet<>();
    }

    public SupportTicketDTO(Long id, String title, String description, SupportTicket.Priority priority,
                           LocalDateTime createdDate, LocalDateTime updatedDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.integrationIds = new HashSet<>();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public SupportTicket.Priority getPriority() {
        return priority;
    }

    public void setPriority(SupportTicket.Priority priority) {
        this.priority = priority;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }

    public Set<Long> getIntegrationIds() {
        return integrationIds;
    }

    public void setIntegrationIds(Set<Long> integrationIds) {
        this.integrationIds = integrationIds;
    }
}


