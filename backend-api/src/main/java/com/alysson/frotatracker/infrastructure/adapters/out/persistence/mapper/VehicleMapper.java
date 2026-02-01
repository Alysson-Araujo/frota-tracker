package com.alysson.frotatracker.infrastructure.adapters.out.persistence.mapper;

import com.alysson.frotatracker.domain.model.Vehicle;
import com.alysson.frotatracker.domain.model.vo.GeoPosition;
import com.alysson.frotatracker.infrastructure.adapters.out.persistence.entity.VehicleEntity;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;
import org.springframework.stereotype.Component;

@Component
public class VehicleMapper {

    private final GeometryFactory geometryFactory;

    public VehicleMapper() {
        // SRID 4326 = WGS 84 (Padrão GPS Mundial)
        this.geometryFactory = new GeometryFactory(new PrecisionModel(), 4326);
    }

    // --- Domain -> Entity (Para Salvar) ---
    public VehicleEntity toEntity(Vehicle domain) {
        if (domain == null) return null;

        Point point = null;
        if (domain.getLastLocation() != null) {
            // JTS usa ordem (longitude, latitude) -> (x, y)
            point = geometryFactory.createPoint(new Coordinate(
                    domain.getLastLocation().longitude(),
                    domain.getLastLocation().latitude()
            ));
        }

        return new VehicleEntity(
                domain.getId(),
                domain.getLicensePlate(),
                domain.getModel(),
                domain.getStatus(),
                point,
                domain.getLastUpdate(),
                null // createdAt é gerenciado pelo banco/JPA
        );
    }

    // --- Entity -> Domain (Para Ler) ---
    public Vehicle toDomain(VehicleEntity entity) {
        if (entity == null) return null;

        GeoPosition position = null;
        if (entity.getLastLocation() != null) {
            // JTS Point getX() = Longitude, getY() = Latitude
            position = new GeoPosition(
                    entity.getLastLocation().getY(), // Lat
                    entity.getLastLocation().getX()  // Lon
            );
        }

        return new Vehicle(
                entity.getId(),
                entity.getLicensePlate(),
                entity.getModel(),
                entity.getStatus(),
                position,
                entity.getLastUpdate()
        );
    }
}