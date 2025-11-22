package com.supnum.td1.shared.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "servers")
public class ServerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "ip_address", nullable = false, unique = true)
    private String ipAddress;

    private Boolean status = false;

    // CORRECTION : Constructeurs sans type de retour
    public ServerEntity() {
        // Constructeur par défaut
    }

    public ServerEntity(String name, String ipAddress) {
        this.name = name;
        this.ipAddress = ipAddress;
        this.status = false;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ServerEntity{id=" + id + ", name='" + name + "', ipAddress='" + ipAddress + "', status=" + status + "}";
    }
}