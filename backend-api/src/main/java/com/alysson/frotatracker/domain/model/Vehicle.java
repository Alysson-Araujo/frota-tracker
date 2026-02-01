package com.alysson.frotatracker.domain.model;


import com.alysson.frotatracker.domain.enums.VehicleStatus;
import com.alysson.frotatracker.domain.model.vo.GeoPosition;
import java.time.Instant;
import java.util.UUID;

public class Vehicle {

    private final UUID id;
    private final String licensePlate;
    private final String model;
    private VehicleStatus status;
    private GeoPosition lastLocation;
    private Instant lastUpdate;

    // Construtor completo
    public Vehicle(UUID id, String licensePlate, String model, VehicleStatus status, GeoPosition lastLocation, Instant lastUpdate) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.model = model;
        this.status = status;
        this.lastLocation = lastLocation;
        this.lastUpdate = lastUpdate;
    }

    // --- COMPORTAMENTOS (Lógica de Negócio) ---

    // Atualiza posição e timestamp. Isso é regra de negócio, não só "set".
    public void updatePosition(GeoPosition newPosition) {
        this.lastLocation = newPosition;
        this.lastUpdate = Instant.now();

        // Regra: Se estava parado e andou, muda status? (Exemplo de lógica futura)
    }

    public void startMaintenance() {
        if (this.status == VehicleStatus.IN_TRANSIT) {
            throw new IllegalStateException("Não pode mandar para manutenção um veículo em trânsito.");
        }
        this.status = VehicleStatus.MAINTENANCE;
    }

    public void finishMaintenance() {
        this.status = VehicleStatus.AVAILABLE;
    }

    public boolean isAvailable() {
        return this.status == VehicleStatus.AVAILABLE;
    }

    // --- GETTERS (Sem Setters públicos para proteger o estado) ---
    public UUID getId() { return id; }
    public String getLicensePlate() { return licensePlate; }
    public String getModel() { return model; }
    public VehicleStatus getStatus() { return status; }
    public GeoPosition getLastLocation() { return lastLocation; }
    public Instant getLastUpdate() { return lastUpdate; }
}