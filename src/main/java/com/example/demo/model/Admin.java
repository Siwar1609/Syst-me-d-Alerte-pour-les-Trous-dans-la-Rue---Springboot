package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    private String role;

    // Constructeur par défaut
    public Admin() {
        super();
    }

    // Constructeur avec paramètres
    public Admin(String username, String password, String email, String phone, String role) {
        super(username, password, email, phone);
        this.role = role;
    }

    // Getters et Setters
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
