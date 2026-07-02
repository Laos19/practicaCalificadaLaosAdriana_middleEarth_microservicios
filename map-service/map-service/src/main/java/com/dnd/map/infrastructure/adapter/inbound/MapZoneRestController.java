package com.dnd.map.infrastructure.adapter.inbound;

import com.dnd.map.application.port.input.MapZoneUseCase;
import com.dnd.map.domain.model.MapZone;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/map/zones")
public class MapZoneRestController {

    private final MapZoneUseCase mapZoneUseCase;

    public MapZoneRestController(MapZoneUseCase mapZoneUseCase) {
        this.mapZoneUseCase = mapZoneUseCase;
    }

    @GetMapping
    public List<MapZone> getAllZones() {
        return mapZoneUseCase.getAllZones();
    }

    @GetMapping("/{id}")
    public MapZone getZoneById(@PathVariable Long id) {
        return mapZoneUseCase.getZoneById(id);
    }

    @GetMapping("/by-race/{raceName}")
    public List<MapZone> getZonesByRace(@PathVariable String raceName) {
        return mapZoneUseCase.getZonesByRace(raceName);
    }

    @PostMapping
    public MapZone createZone(@RequestBody Map<String, Object> request) {
        String name         = (String) request.get("name");
        String description  = (String) request.get("description");
        double centerX      = toDouble(request.get("centerX"));
        double centerY      = toDouble(request.get("centerY"));
        double radius       = toDouble(request.get("radius"));
        String color        = (String) request.get("color");
        String allowedRaces = (String) request.get("allowedRaces");
        return mapZoneUseCase.createZone(name, description, centerX, centerY,
                                         radius, color, allowedRaces);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteZone(@PathVariable Long id) {
        mapZoneUseCase.deleteZone(id);
        return ResponseEntity.noContent().build();
    }

    private double toDouble(Object value) {
        if (value instanceof Number) return ((Number) value).doubleValue();
        return Double.parseDouble(value.toString());
    }
}
