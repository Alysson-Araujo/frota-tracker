package com.alysson.frotatracker.domain.ports.out;

import com.alysson.frotatracker.domain.model.Vehicle;

public interface EventPublisherPort {
    void publishVehicleUpdate(Vehicle vehicle, Double speed);
}