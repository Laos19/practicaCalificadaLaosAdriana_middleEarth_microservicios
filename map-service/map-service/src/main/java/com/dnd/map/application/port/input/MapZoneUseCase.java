package com.dnd.map.application.port.input;

import com.dnd.map.domain.model.MapZone;
import java.util.List;

public interface MapZoneUseCase {
    MapZone createZone(String name, String description, double centerX, double centerY,
                       double radius, String color, String allowedRaces);
    List<MapZone> getAllZones();
    MapZone getZoneById(Long id);
    List<MapZone> getZonesByRace(String raceName);
    void deleteZone(Long id);
}
