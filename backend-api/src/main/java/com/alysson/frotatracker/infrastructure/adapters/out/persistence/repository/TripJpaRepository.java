package com.alysson.frotatracker.infrastructure.adapters.out.persistence.repository;

import com.alysson.frotatracker.domain.enums.TripStatus;
import com.alysson.frotatracker.infrastructure.adapters.out.persistence.entity.TripEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TripJpaRepository extends JpaRepository<TripEntity, UUID> {

    // Encontrar a viagem ativa de um veículo específico
    @Query("SELECT t FROM TripEntity t WHERE t.vehicle.id = :vehicleId AND t.status = 'ACTIVE'")
    Optional<TripEntity> findActiveTripByVehicle(@Param("vehicleId") UUID vehicleId);

    List<TripEntity> findByDriverIdAndStatus(UUID driverId, TripStatus status);
}