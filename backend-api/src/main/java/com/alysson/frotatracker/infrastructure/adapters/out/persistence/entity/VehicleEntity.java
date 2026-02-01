package com.alysson.frotatracker.infrastructure.adapters.out.persistence.entity;


import com.alysson.frotatracker.domain.enums.VehicleStatus;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.locationtech.jts.geom.Point;

import java.time.Instant;

@Entity
@Table(name = "vehicles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "license_plate", unique = true, nullable = false, length = 20)
    private String licensePlate;

    @Column(nullable = false, length = 100)
    private String model;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private VehicleStatus status;

    // O "Pulo do Gato": Mapeamento Geoespacial
    @Column(name = "last_location", columnDefinition = "geometry(Point,4326)")
    private Point lastLocation;

    @Column(name = "last_update")
    private Instant lastUpdate;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;
}