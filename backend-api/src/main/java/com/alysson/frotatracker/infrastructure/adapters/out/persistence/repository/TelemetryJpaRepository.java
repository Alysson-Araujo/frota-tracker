package com.alysson.frotatracker.infrastructure.adapters.out.persistence.repository;

import com.alysson.frotatracker.infrastructure.adapters.out.persistence.entity.TelemetryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface TelemetryJpaRepository extends JpaRepository<TelemetryEntity, UUID> {

    // Buscar todo o histórico de uma viagem ordenado por tempo
    List<TelemetryEntity> findByTripIdOrderByTimestampAsc(UUID tripId);

    // Buscar histórico de um período específico
    List<TelemetryEntity> findByTripIdAndTimestampBetweenOrderByTimestampAsc(
            UUID tripId,
            Instant start,
            Instant end
    );
}