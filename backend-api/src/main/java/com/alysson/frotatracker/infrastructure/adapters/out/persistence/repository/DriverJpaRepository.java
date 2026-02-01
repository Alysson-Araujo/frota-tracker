package com.alysson.frotatracker.infrastructure.adapters.out.persistence.repository;


import com.alysson.frotatracker.infrastructure.adapters.out.persistence.entity.DriverEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DriverJpaRepository extends JpaRepository<DriverEntity, UUID> {

    Optional<DriverEntity> findByLicenseNumber(String licenseNumber);

    // Ex: Buscar apenas motoristas ativos
    boolean existsByLicenseNumberAndStatus(String licenseNumber, String status);
}