package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;
    private Boolean read = false;
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "alert_id")
    private Alert alert;

    @ManyToOne
    @JoinColumn(name = "agent_id")
    private MunicipalAgent recipient;

    // Constructeur par défaut
    public Notification() {}

    // Constructeur avec paramètres
    public Notification(String message, Alert alert, MunicipalAgent recipient) {
        this.message = message;
        this.alert = alert;
        this.recipient = recipient;
        this.read = false;
        this.createdAt = LocalDateTime.now();
    }

    // Getters et Setters
    public Long getId() { return id; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Boolean getRead() { return read; }
    public void setRead(Boolean read) { this.read = read; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public Alert getAlert() { return alert; }
    public void setAlert(Alert alert) { this.alert = alert; }

    public MunicipalAgent getRecipient() { return recipient; }
    public void setRecipient(MunicipalAgent recipient) { this.recipient = recipient; }
}
