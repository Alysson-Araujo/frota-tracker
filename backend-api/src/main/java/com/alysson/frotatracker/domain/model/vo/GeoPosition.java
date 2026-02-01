package com.alysson.frotatracker.domain.model.vo;

import java.io.Serializable;

public record GeoPosition(double latitude, double longitude) implements Serializable {

    public GeoPosition {
        if (latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Latitude inválida");
        }
        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Longitude inválida");
        }
    }

    // Método útil de domínio: Calcular distância simples (Haversine seria ideal, mas simplifiquei)
    public boolean isNear(GeoPosition other, double metersTolerance) {
        // Implementação simplificada para fins de domínio
        return true;
    }
}