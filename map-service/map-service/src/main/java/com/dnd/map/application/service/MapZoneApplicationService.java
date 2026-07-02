package com.dnd.map.application.service;

import com.dnd.map.application.port.input.MapZoneUseCase;
import com.dnd.map.application.port.output.MapZoneRepository;
import com.dnd.map.domain.model.MapZone;
import java.util.List;

public class MapZoneApplicationService implements MapZoneUseCase {

    private final MapZoneRepository mapZoneRepository;

    public MapZoneApplicationService(MapZoneRepository mapZoneRepository) {
        this.mapZoneRepository = mapZoneRepository;
    }
    @Override
    public MapZone createZone(String name, String description, double centerX, double centerY,
                              double radius, String color, String allowedRaces) {
        MapZone zone = new MapZone(name, description, centerX, centerY, radius, color, allowedRaces);
        return mapZoneRepository.save(zone);
    }
    @Override
    public List<MapZone> getAllZones() {
        return mapZoneRepository.findAll();
    }
    @Override
    public MapZone getZoneById(Long id) {
        return mapZoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Zona no encontrada con id: " + id));
    }
    @Override
    public List<MapZone> getZonesByRace(String raceName) {
        return mapZoneRepository.findByAllowedRacesContaining(raceName);
    }
    @Override
    public void deleteZone(Long id) {
        mapZoneRepository.deleteById(id);
    }
}
