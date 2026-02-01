package com.alysson.frotatracker.infrastructure.config.websocket.dto;

import java.util.UUID;

// Record: Perfeito para DTOs imutáveis de transferência de dados
public record VehicleLocationDto(
        UUID vehicleId,
        String licensePlate,
        double lat,
        double lng,
        String status,
        Double speed // Velocidade em km/h
) {}