package com.alysson.frotatracker.domain.ports.out;

import com.alysson.frotatracker.domain.enums.VehicleStatus;
import com.alysson.frotatracker.domain.model.Vehicle;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VehicleRepositoryPort {
    Vehicle save(Vehicle vehicle);
    Optional<Vehicle> findById(UUID id);
    List<Vehicle> findAll();
    List<Vehicle> findByStatus(VehicleStatus status);
    void deleteAll();
}