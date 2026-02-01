package com.alysson.frotatracker.infrastructure.adapters.in.scheduler;

import com.alysson.frotatracker.application.service.VehicleService;
import com.alysson.frotatracker.domain.model.Vehicle;
import com.alysson.frotatracker.domain.enums.VehicleStatus;
import com.alysson.frotatracker.domain.model.vo.GeoPosition;
import com.alysson.frotatracker.domain.ports.out.VehicleRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Random;

@Component
@Slf4j // Logger
@RequiredArgsConstructor
public class SimulationJob {

    private final VehicleService vehicleService;
    private final VehicleRepositoryPort vehicleRepository;
    private final Random random = new Random();

    // Quantidade de veículos na frota
    private static final int FLEET_SIZE = 5;

    // Pontos iniciais espalhados por São Paulo (5 bairros distantes)
    private final List<GeoPosition> startingPoints = List.of(
            new GeoPosition(-23.561684, -46.655981),  // 1. Paulista
            new GeoPosition(-23.587416, -46.657634),  // 2. Ibirapuera
            new GeoPosition(-23.550309, -46.634200),  // 3. Centro (Sé)
            new GeoPosition(-23.566373, -46.702966),  // 4. Pinheiros
            new GeoPosition(-23.540864, -46.574283)   // 5. Tatuapé
    );


    // Quando a aplicação subir, faz RESET e cria os veículos
    @EventListener(ApplicationReadyEvent.class)
    public void initData() {
        // RESET: Limpa todos os veículos antigos do banco
        log.info("Limpando veículos antigos do banco de dados...");
        vehicleRepository.deleteAll();

        log.info("Criando frota de {} veículos espalhados por São Paulo...", FLEET_SIZE);

        for (int i = 0; i < FLEET_SIZE; i++) {
            // Gera placa única (FROTA-01, FROTA-02, etc.)
            String licensePlate = String.format("FROTA-%02d", i + 1);

            // Usa coordenada fixa correspondente ao índice do veículo
            GeoPosition initialPosition = startingPoints.get(i);

            Vehicle vehicle = new Vehicle(
                    null, // ID gerado pelo banco
                    licensePlate,
                    "Scania R450",
                    VehicleStatus.IN_TRANSIT,
                    initialPosition,
                    Instant.now()
            );

            Vehicle saved = vehicleRepository.save(vehicle);


            log.info("Veículo Criado: ID={} Placa={} Local=[{}, {}]",
                    saved.getId(), saved.getLicensePlate(),
                    initialPosition.latitude(), initialPosition.longitude());
        }

        log.info("Frota de {} veículos criada com sucesso!", FLEET_SIZE);
    }

    // Espera 5s após o app subir, depois executa a cada 3s APÓS o término da execução anterior
    @Scheduled(initialDelay = 5000, fixedDelay = 3000)
    public void moveTruck() {
        // Busca todos os veículos da frota
        List<Vehicle> vehicles = vehicleRepository.findAll();

        if (vehicles.isEmpty()) {
            log.warn("Nenhum veículo encontrado na frota");
            return;
        }

        // Itera sobre cada veículo e atualiza sua posição
        for (Vehicle vehicle : vehicles) {
            // Pega a posição atual do veículo
            double currentLat = vehicle.getLastLocation().latitude();
            double currentLng = vehicle.getLastLocation().longitude();

            // Gera nova posição somando um pequeno valor aleatório (movimento livre pelo bairro)
            double newLat = currentLat + (random.nextDouble() - 0.5) * 0.002;
            double newLng = currentLng + (random.nextDouble() - 0.5) * 0.002;

            // Gera velocidade aleatória entre 40.0 e 90.0 km/h
            double speed = 40.0 + (random.nextDouble() * 50.0);
            // Arredonda para 2 casas decimais
            speed = Math.round(speed * 100.0) / 100.0;

            log.info("Veículo {} movendo para: Lat={}, Lng={}, Velocidade={} km/h",
                    vehicle.getLicensePlate(), newLat, newLng, speed);

            // Chama o Service (Clean Architecture) - envia WebSocket para cada veículo
            vehicleService.updateVehicleLocation(
                    vehicle.getId(),
                    newLat,
                    newLng,
                    speed
            );
        }
    }
}