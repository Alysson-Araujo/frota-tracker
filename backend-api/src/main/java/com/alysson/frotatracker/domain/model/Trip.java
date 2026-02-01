package com.alysson.frotatracker.domain.model;

import com.alysson.frotatracker.domain.enums.TripStatus;
import com.alysson.frotatracker.domain.model.vo.GeoPosition;

import java.time.Instant;
import java.util.UUID;

public class Trip {
    private final UUID id;
    private final UUID vehicleId; // Referência por ID para evitar acoplamento forte
    private final UUID driverId;
    private TripStatus status;
    private GeoPosition origin;
    private GeoPosition destination;
    private Instant startTime;
    private Instant endTime;

    public Trip(UUID id, UUID vehicleId, UUID driverId, GeoPosition origin, GeoPosition destination) {
        this.id = id;
        this.vehicleId = vehicleId;
        this.driverId = driverId;
        this.origin = origin;
        this.destination = destination;
        this.status = TripStatus.SCHEDULED;
    }

    // --- COMPORTAMENTOS ---

    public void start() {
        if (this.status != TripStatus.SCHEDULED) {
            throw new IllegalStateException("A viagem só pode ser iniciada se estiver agendada.");
        }
        this.status = TripStatus.ACTIVE;
        this.startTime = Instant.now();
    }

    public void complete() {
        if (this.status != TripStatus.ACTIVE) {
            throw new IllegalStateException("A viagem precisa estar ativa para ser completada.");
        }
        this.status = TripStatus.COMPLETED;
        this.endTime = Instant.now();
    }

    // Getters omitidos para brevidade, mas devem existir
    public UUID getId() { return id; }
    public UUID getVehicleId() { return vehicleId; }
    public TripStatus getStatus() { return status; }
}