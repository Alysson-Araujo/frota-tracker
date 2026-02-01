package com.alysson.frotatracker.application.service;

import com.alysson.frotatracker.domain.model.Vehicle;
import com.alysson.frotatracker.domain.model.vo.GeoPosition;
import com.alysson.frotatracker.domain.ports.out.EventPublisherPort;
import com.alysson.frotatracker.domain.ports.out.VehicleRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepositoryPort vehicleRepository;
    private final EventPublisherPort eventPublisher;

    @Transactional // Garante que o banco não fique inconsistente
    public void updateVehicleLocation(UUID vehicleId, double lat, double lng, Double speed) {
        // 1. Busca o veículo (Se não achar, lança erro)
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado: " + vehicleId));

        // 2. Atualiza o estado no DOMÍNIO (Lógica de negócio aqui)
        GeoPosition newPosition = new GeoPosition(lat, lng);
        vehicle.updatePosition(newPosition);

        // 3. Persiste o novo estado (Adapter de Persistência)
        vehicleRepository.save(vehicle);

        // 4. Notifica o mundo externo (Adapter de WebSocket)
        eventPublisher.publishVehicleUpdate(vehicle, speed);
    }
}