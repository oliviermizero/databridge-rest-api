package com.databridge.databridgerestapi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Entity class representing a Support Ticket
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * A SupportTicket represents an issue or request related to integrations.
 * Supports many-to-many relationship with Integration entities.
 */
@Entity
@Table(name = "support_tickets")
public class SupportTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;

    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @ManyToMany(mappedBy = "supportTickets", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private Set<Integration> integrations = new HashSet<>();

    /**
     * Enum representing the priority level of a support ticket
     */
    public enum Priority {
        LOW, MEDIUM, HIGH
    }

    // Constructors
    public SupportTicket() {
    }

    public SupportTicket(String title, String description, Priority priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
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

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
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

    public Set<Integration> getIntegrations() {
        return integrations;
    }

    public void setIntegrations(Set<Integration> integrations) {
        this.integrations = integrations;
    }

    // Helper methods
    public void addIntegration(Integration integration) {
        this.integrations.add(integration);
        integration.getSupportTickets().add(this);
    }

    public void removeIntegration(Integration integration) {
        this.integrations.remove(integration);
        integration.getSupportTickets().remove(this);
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedDate = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        if (this.createdDate == null) {
            this.createdDate = LocalDateTime.now();
        }
        if (this.updatedDate == null) {
            this.updatedDate = LocalDateTime.now();
        }
    }

    @Override
    public String toString() {
        return "SupportTicket{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", priority=" + priority +
                ", createdDate=" + createdDate +
                '}';
    }
}



