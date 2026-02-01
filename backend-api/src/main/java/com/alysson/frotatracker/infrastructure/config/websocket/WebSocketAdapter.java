package com.alysson.frotatracker.infrastructure.config.websocket;

import com.alysson.frotatracker.domain.model.Vehicle;
import com.alysson.frotatracker.domain.ports.out.EventPublisherPort;
import com.alysson.frotatracker.infrastructure.config.websocket.dto.VehicleLocationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WebSocketAdapter implements EventPublisherPort {

    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public void publishVehicleUpdate(Vehicle vehicle, Double speed) {
        if (vehicle.getLastLocation() == null) return;

        // Converte Domínio -> DTO Leve
        VehicleLocationDto dto = new VehicleLocationDto(
                vehicle.getId(),
                vehicle.getLicensePlate(),
                vehicle.getLastLocation().latitude(),
                vehicle.getLastLocation().longitude(),
                vehicle.getStatus().name(),
                speed
        );

        // Envia para o tópico público
        // O Angular estará ouvindo em: /topic/vehicles
        messagingTemplate.convertAndSend("/topic/vehicles", dto);
    }
}