package com.alysson.frotatracker.domain.model;

import java.util.UUID;

public class Driver {
    private final UUID id;
    private String name;
    private String licenseNumber; // CNH
    private boolean active;

    public Driver(UUID id, String name, String licenseNumber, boolean active) {
        this.id = id;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.active = active;
    }

    public void deactivate() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getLicenseNumber() { return licenseNumber; }
    public boolean isActive() { return active; }
}