package com.databridge.databridgerestapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.util.HashSet;
import java.util.Set;

/**
 * Entity class representing an Integration (data connection)
 * 
 * @author Olivier Mizero
 * @version 1.0.0
 * 
 * An Integration represents a data connection between the platform and a client system.
 * Has many-to-one relationship with Client and many-to-many with SupportTicket.
 */
@Entity
@Table(name = "integrations")
public class Integration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IntegrationType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IntegrationStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    @NotNull(message = "Client is required")
    private Client client;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "integration_support_tickets",
            joinColumns = @JoinColumn(name = "integration_id"),
            inverseJoinColumns = @JoinColumn(name = "support_ticket_id")
    )
    private Set<SupportTicket> supportTickets = new HashSet<>();

    /**
     * Enum representing the type of integration
     */
    public enum IntegrationType {
        EDI, API, PUNCHOUT
    }

    /**
     * Enum representing the status of an integration
     */
    public enum IntegrationStatus {
        ACTIVE, PENDING, FAILED
    }

    // Constructors
    public Integration() {
    }

    public Integration(IntegrationType type, IntegrationStatus status, Client client) {
        this.type = type;
        this.status = status;
        this.client = client;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public IntegrationType getType() {
        return type;
    }

    public void setType(IntegrationType type) {
        this.type = type;
    }

    public IntegrationStatus getStatus() {
        return status;
    }

    public void setStatus(IntegrationStatus status) {
        this.status = status;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Set<SupportTicket> getSupportTickets() {
        return supportTickets;
    }

    public void setSupportTickets(Set<SupportTicket> supportTickets) {
        this.supportTickets = supportTickets;
    }

    // Helper methods
    public void addSupportTicket(SupportTicket supportTicket) {
        this.supportTickets.add(supportTicket);
        supportTicket.getIntegrations().add(this);
    }

    public void removeSupportTicket(SupportTicket supportTicket) {
        this.supportTickets.remove(supportTicket);
        supportTicket.getIntegrations().remove(this);
    }

    @Override
    public String toString() {
        return "Integration{" +
                "id=" + id +
                ", type=" + type +
                ", status=" + status +
                ", client=" + (client != null ? client.getId() : null) +
                '}';
    }
}


