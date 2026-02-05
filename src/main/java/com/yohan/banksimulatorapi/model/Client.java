package com.yohan.banksimulatorapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String document;
    private boolean active = true;

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDocument() { return document; }
    public boolean isActive() { return active; }

    public void setName(String name) { this.name = name; }
    public void setDocument(String document) { this.document = document; }
    public void setActive(boolean active) { this.active = active; }
}
