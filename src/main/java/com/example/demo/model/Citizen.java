package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@DiscriminatorValue("CITIZEN")
public class Citizen extends User {

    private String address;
    private String city;
    private String postalCode;

    @OneToMany(mappedBy = "creator", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Alert> alerts;

    // Constructeur par défaut
    public Citizen() {
        super();
    }

    // Constructeur avec paramètres
    public Citizen(String username, String password, String email, String phone,
                   String address, String city, String postalCode) {
        super(username, password, email, phone);
        this.address = address;
        this.city = city;
        this.postalCode = postalCode;
    }

    // Getters et Setters
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public List<Alert> getAlerts() {
        return alerts;
    }

    public void setAlerts(List<Alert> alerts) {
        this.alerts = alerts;
    }
}
