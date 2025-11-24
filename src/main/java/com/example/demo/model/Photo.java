package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Photo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String url;
    private String caption;

    @ManyToOne
    @JoinColumn(name = "alert_id")
    private Alert alert;

    // Constructeur par défaut
    public Photo() {}

    // Constructeur avec paramètres
    public Photo(String url, String caption, Alert alert) {
        this.url = url;
        this.caption = caption;
        this.alert = alert;
    }

    // Getters et Setters
    public Long getId() { return id; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getCaption() { return caption; }
    public void setCaption(String caption) { this.caption = caption; }

    public Alert getAlert() { return alert; }
    public void setAlert(Alert alert) { this.alert = alert; }
}
