package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@DiscriminatorValue("AGENT")
public class MunicipalAgent extends User {

    private String department;
    private String role;

    @OneToMany(mappedBy = "recipient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Notification> notifications;

    // Constructeur par défaut
    public MunicipalAgent() {
        super();
    }

    // Constructeur avec paramètres
    public MunicipalAgent(String username, String password, String email, String phone,
                          String department, String role) {
        super(username, password, email, phone);
        this.department = department;
        this.role = role;
    }

    // Getters et Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<Notification> getNotifications() {
        return notifications;
    }

    public void setNotifications(List<Notification> notifications) {
        this.notifications = notifications;
    }
}
