package com.alysson.frotatracker.domain.model;

import com.alysson.frotatracker.domain.model.vo.GeoPosition;

import java.time.Instant;
import java.util.UUID;

public class Telemetry {
    private final UUID id;
    private final UUID tripId;
    private final Instant timestamp;
    private final GeoPosition position;
    private final double speed;
    private final double heading;

    public Telemetry(UUID id, UUID tripId, Instant timestamp, GeoPosition position, double speed, double heading) {
        this.id = id;
        this.tripId = tripId;
        this.timestamp = timestamp;
        this.position = position;
        this.speed = speed;
        this.heading = heading;
    }

    // Apenas Getters. Telemetria nunca muda depois de criada.
    public GeoPosition getPosition() { return position; }
    public double getSpeed() { return speed; }
    // ...
}