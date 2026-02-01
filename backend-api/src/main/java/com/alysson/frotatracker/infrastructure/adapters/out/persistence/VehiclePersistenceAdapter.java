package com.alysson.frotatracker.infrastructure.adapters.out.persistence;

import com.alysson.frotatracker.domain.enums.VehicleStatus;
import com.alysson.frotatracker.domain.model.Vehicle;
import com.alysson.frotatracker.domain.ports.out.VehicleRepositoryPort;
import com.alysson.frotatracker.infrastructure.adapters.out.persistence.entity.VehicleEntity;
import com.alysson.frotatracker.infrastructure.adapters.out.persistence.mapper.VehicleMapper;
import com.alysson.frotatracker.infrastructure.adapters.out.persistence.repository.VehicleJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor // Injeta o repository e o mapper via construtor
public class VehiclePersistenceAdapter implements VehicleRepositoryPort {

    private final VehicleJpaRepository jpaRepository;
    private final VehicleMapper mapper;

    @Override
    public Vehicle save(Vehicle vehicle) {
        VehicleEntity entity = mapper.toEntity(vehicle);
        VehicleEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Vehicle> findById(UUID id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Vehicle> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Vehicle> findByStatus(VehicleStatus status) {
        return jpaRepository.findByStatus(status).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAll() {
        jpaRepository.deleteAll();
    }
}