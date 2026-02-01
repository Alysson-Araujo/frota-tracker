package com.alysson.frotatracker.infrastructure.adapters.out.persistence.repository;

import com.alysson.frotatracker.domain.enums.VehicleStatus;
import com.alysson.frotatracker.infrastructure.adapters.out.persistence.entity.VehicleEntity;
import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VehicleJpaRepository extends JpaRepository<VehicleEntity, UUID> {

    // Método padrão do JPA
    Optional<VehicleEntity> findByLicensePlate(String licensePlate);

    // Método padrão: Buscar por status
    List<VehicleEntity> findByStatus(VehicleStatus status);

    /**
     * Query Espacial (PostGIS): Encontra veículos num raio (em metros).
     * ST_DWithin: Função do PostGIS que verifica se a geometria A está dentro da distância D da geometria B.
     * cast(geography): Necessário para calcular em METROS, não em graus.
     */
    @Query(value = """
        SELECT v.* FROM vehicles v
        WHERE ST_DWithin(
            v.last_location::geography,
            :point::geography,
            :distanceInMeters
        )
        AND v.status = 'AVAILABLE'
        """, nativeQuery = true)
    List<VehicleEntity> findAvailableVehiclesNear(
            @Param("point") Point point,
            @Param("distanceInMeters") double distanceInMeters
    );
}