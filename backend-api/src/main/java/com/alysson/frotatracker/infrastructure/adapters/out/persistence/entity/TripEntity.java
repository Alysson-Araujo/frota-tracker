package com.alysson.frotatracker.infrastructure.adapters.out.persistence.entity;

import com.alysson.frotatracker.domain.enums.TripStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Point;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "trips")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TripEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private VehicleEntity vehicle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id", nullable = false)
    private DriverEntity driver;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private TripStatus status;

    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    // Pontos Geográficos
    @Column(name = "origin_point", columnDefinition = "geometry(Point,4326)")
    private Point originPoint;

    @Column(name = "destination_point", columnDefinition = "geometry(Point,4326)")
    private Point destinationPoint;

    // A rota completa desenhada (Linha)
    @Column(name = "planned_route", columnDefinition = "geometry(LineString,4326)")
    private LineString plannedRoute;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;
}