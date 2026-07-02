package com.dnd.map.application.port.output;

import com.dnd.map.domain.model.MapZone;
import java.util.List;
import java.util.Optional;

public interface MapZoneRepository {
    MapZone save(MapZone zone);
    List<MapZone> findAll();
    Optional<MapZone> findById(Long id);
    List<MapZone> findByAllowedRacesContaining(String raceName);
    void deleteById(Long id);
}
